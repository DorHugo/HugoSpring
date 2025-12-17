package be.kdg.java.parser;

public class TemplateRenderer extends BasicJavaBaseVisitor<String> {
    private final Object model;

    public TemplateRenderer(Object model) {
        this.model = model;
    }

    @Override
    public String visitTemplate(BasicJavaParser.TemplateContext ctx) {
        StringBuilder sb = new StringBuilder();
        for (var child : ctx.children) {
            sb.append(child.accept(this));
        }
        return sb.toString();
    }

    @Override
    public String visitExpr(BasicJavaParser.ExprContext ctx) {
        if (model instanceof String) {
            return (String) model;
        }
        return "";
    }

    @Override
    public String visitText(BasicJavaParser.TextContext ctx) {
        return ctx.getText();
    }
}
