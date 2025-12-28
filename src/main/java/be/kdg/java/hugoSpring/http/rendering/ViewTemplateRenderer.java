package be.kdg.java.hugoSpring.http.rendering;

import be.kdg.java.hugoSpring.http.listener.HttpListener;
import be.kdg.java.hugoSpring.parser.TemplateRenderer;
import be.kdg.java.hugoSpring.parser.generated.BasicJavaLexer;
import be.kdg.java.hugoSpring.parser.generated.BasicJavaParser;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;


public class ViewTemplateRenderer {
    private static final Logger logger = LoggerFactory.getLogger(ViewTemplateRenderer.class);

    public String render(String viewName, Object model) throws Exception {
        logger.info("Started parsing view template: {}", viewName);
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("views/" + viewName + ".html");
        if (inputStream == null) {
            logger.error("Could not load view template {}", viewName);
            throw new FileNotFoundException("View " + viewName + " not found in /views");
        }

        String templateContent = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);

        CharStream charStream = CharStreams.fromString(templateContent);
        BasicJavaLexer lexer = new BasicJavaLexer(charStream);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        BasicJavaParser parser = new BasicJavaParser(tokens);

        BasicJavaParser.TemplateContext context = parser.template();

        TemplateRenderer visitor = new TemplateRenderer(model);
        return visitor.visit(context);
    }

}

