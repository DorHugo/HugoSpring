package be.kdg.java.http;

import be.kdg.java.http.enums.HttpCode;
import be.kdg.java.parser.BasicJavaLexer;
import be.kdg.java.parser.BasicJavaParser;
import be.kdg.java.parser.TemplateRenderer;
import be.kdg.java.routing.RouteEntry;
import be.kdg.java.routing.Routes;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class MessageHandler {
    private final Routes routes;

    public MessageHandler() {
        this.routes = new Routes();
    }

    public String handleMessage(String path) {
        String[] parts = path.split("\\?", 2);
        String requestPath = parts[0];
        Map<String, String> queryParams = parseQueryString(parts.length > 1 ? parts[1] : "");

        // Vind route en path variables
        RouteEntryMatch match = routes.findRouteEntryFromPath(requestPath);

        if (match == null) {
            return HttpResponse.builder()
                    .statusCode(HttpCode.NOT_FOUND)
                    .body("Route not found: " + requestPath)
                    .header("Content-Type", "text/plain")
                    .build();
        }

        RouteEntry route = match.route();
        Map<String, String> pathParams = decodeMap(match.pathParams());

        HttpResponse response = route.executeMethod(pathParams, queryParams);

        if (response == null) {
            return HttpResponse.builder()
                    .statusCode(HttpCode.INTERNAL_SERVER_ERROR)
                    .body("Controller returned null")
                    .header("Content-Type", "text/plain")
                    .build();
        }

        // Render view of return body
        try {
            if (response.getView() != null && !response.getView().isBlank()) {
                String renderedHtml = renderTemplate(response.getView(), response.getModel());
                return HttpResponse.builder()
                        .statusCode(HttpCode.OK)
                        .body(renderedHtml)
                        .header("Content-Type", "text/html")
                        .build();
            } else {
                return HttpResponse.builder()
                        .statusCode(HttpCode.OK)
                        .body("")
                        .header("Content-Type", "text/plain")
                        .build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return HttpResponse.builder()
                    .statusCode(HttpCode.INTERNAL_SERVER_ERROR)
                    .body("Unable to parse view: " + e.getMessage())
                    .header("Content-Type", "text/plain")
                    .build();
        }
    }

    private Map<String, String> parseQueryString(String query) {
        Map<String, String> map = new HashMap<>();
        if (query == null || query.isBlank()) return map;

        for (String param : query.split("&")) {
            String[] kv = param.split("=", 2);
            String key = kv[0];
            String value = kv.length > 1 ? URLDecoder.decode(kv[1], StandardCharsets.UTF_8) : "";
            map.put(key, value);
        }
        return map;
    }

    private Map<String, String> decodeMap(Map<String, String> map) {
        Map<String, String> decoded = new HashMap<>();
        for (var entry : map.entrySet()) {
            decoded.put(entry.getKey(), URLDecoder.decode(entry.getValue(), StandardCharsets.UTF_8));
        }
        return decoded;
    }

    private String renderTemplate(String viewName, Object model) throws Exception {
        String templatePath = "./src/main/java/be/kdg/java/views/" + viewName + ".html";
        String templateContent = Files.readString(Paths.get(templatePath));

        CharStream charStream = CharStreams.fromString(templateContent);
        BasicJavaLexer lexer = new BasicJavaLexer(charStream);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        BasicJavaParser parser = new BasicJavaParser(tokens);

        BasicJavaParser.TemplateContext context = parser.template();
        TemplateRenderer visitor = new TemplateRenderer(model);
        return visitor.visit(context);
    }
}
