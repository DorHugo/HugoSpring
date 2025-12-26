package be.kdg.java.hugoSpring.http.rendering;

import be.kdg.java.hugoSpring.parser.BasicJavaLexer;
import be.kdg.java.hugoSpring.parser.BasicJavaParser;
import be.kdg.java.hugoSpring.parser.TemplateRenderer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.nio.file.Files;
import java.nio.file.Paths;


public class ViewTemplateRenderer {
    public String render(String viewName, Object model) throws Exception {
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

