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

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;

public class MessageHandler {
    private final Routes routes;

    public MessageHandler() {
        this.routes = new Routes();
    }

    public String handleMessage(String path) {
        // Vind de route + path parameters
        RouteEntryMatch match = routes.findRouteEntryFromPath(path);

        if (match == null) {
            return HttpResponse.builder()
                    .statusCode(HttpCode.NOT_FOUND)
                    .body("Route not found: " + path)
                    .header("Content-Type", "text/plain")
                    .build();
        }

        RouteEntry route = match.route();
        Map<String, String> pathParams = match.pathParams();

        HttpResponse response = route.executeMethod(pathParams);

        if (response == null) {
            return HttpResponse.builder()
                    .statusCode(HttpCode.INTERNAL_SERVER_ERROR)
                    .body("Controller returned null")
                    .header("Content-Type", "text/plain")
                    .build();
        }

        try {
            String viewName = response.getView();
            if (viewName == null || viewName.isBlank()) {
                return HttpResponse.builder()
                        .statusCode(HttpCode.NO_CONTENT)
                        .header("Content-Type", "text/plain")
                        .build();
            }

            String renderedHtml = renderTemplate(viewName, response.getModel());

            return HttpResponse.builder()
                    .statusCode(HttpCode.OK)
                    .body(renderedHtml)
                    .header("Content-Type", "text/html")
                    .build();

        } catch (Exception e) {
            e.printStackTrace();
            return HttpResponse.builder()
                    .statusCode(HttpCode.INTERNAL_SERVER_ERROR)
                    .body("Unable to parse view: " + e.getMessage())
                    .header("Content-Type", "text/plain")
                    .build();
        }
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
