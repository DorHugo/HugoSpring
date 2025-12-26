package be.kdg.java.http;

import be.kdg.java.http.enums.HttpCode;
import be.kdg.java.parser.*;
import be.kdg.java.routing.RouteEntry;
import be.kdg.java.routing.Routes;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;

public class MessageHandler {
    private final Routes routes;

    public MessageHandler() {
        this.routes = new Routes();
    }

    public String handleMessage(String path) {

        RouteEntry respondseRoute = routes.findRouteEntryFromPath(path);

        if (respondseRoute == null)
            return HttpResponse.builder()
                    .statusCode(HttpCode.NOT_FOUND)
                    .build();

        HttpResponse response = respondseRoute.executeMethod();

        try {
            String viewName = response.getView();

            String templatePath = "./src/main/java/be/kdg/java/views/" + viewName + ".html";
            String templateContent = Files.readString(Paths.get(templatePath));

            CharStream charStream = CharStreams.fromString(templateContent);
            BasicJavaLexer lexer = new BasicJavaLexer(charStream);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            BasicJavaParser parser = new BasicJavaParser(tokens);

            BasicJavaParser.TemplateContext context = parser.template();
            Object model = response.getModel();

            TemplateRenderer visitor = new TemplateRenderer(model);
            String renderedHtml = visitor.visit(context);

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


}
