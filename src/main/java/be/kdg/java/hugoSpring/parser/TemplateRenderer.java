package be.kdg.java.hugoSpring.parser;

import be.kdg.java.hugoSpring.parser.generated.BasicJavaBaseVisitor;
import be.kdg.java.hugoSpring.parser.generated.BasicJavaParser;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class TemplateRenderer extends BasicJavaBaseVisitor<String> {
    private final Object model;

    public TemplateRenderer(Object model) {
        this.model = model;
    }

    @Override
    public String visitTemplate(BasicJavaParser.TemplateContext ctx) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ctx.getChildCount(); i++) {
            String result = visit(ctx.getChild(i));
            if (result != null) sb.append(result);
        }
        return sb.toString();
    }

    @Override
    public String visitModelProperty(BasicJavaParser.ModelPropertyContext ctx) {
        // FIX: Check welke van de twee tokens aanwezig is
        String prefix = (ctx.MODEL_KW() != null)
                ? ctx.MODEL_KW().getText()
                : ctx.VAR_REF().getText();

        String propertyName = ctx.ID().getText();
        Object value = resolveProperty(model, propertyName);

        return value != null ? String.valueOf(value) : "";
    }

    @Override
    public String visitModelBase(BasicJavaParser.ModelBaseContext ctx) {
        String prefix = (ctx.MODEL_KW() != null)
                ? ctx.MODEL_KW().getText()
                : ctx.VAR_REF().getText();

        return model != null ? String.valueOf(model) : "";
    }

    @Override
    public String visitIfStatement(BasicJavaParser.IfStatementContext ctx) {
        String conditionResult = visit(ctx.expr());
        boolean isTrue = "true".equalsIgnoreCase(conditionResult);

        if (isTrue) {
            return visit(ctx.template(0));
        } else if (ctx.ELSE_KW() != null) {
            return visit(ctx.template(1));
        }
        return "";
    }

    @Override
    public String visitForStatement(BasicJavaParser.ForStatementContext ctx) {
        String iteratorName = ctx.ID().getText();
        Object collection = visitForCollection(ctx.expr());

        if (!(collection instanceof Iterable<?>)) return "";

        StringBuilder sb = new StringBuilder();
        for (Object item : (Iterable<?>) collection) {
            TemplateRenderer subRenderer = new TemplateRenderer(item) {
                @Override
                public String visitModelProperty(BasicJavaParser.ModelPropertyContext subCtx) {
                    String prefix = (subCtx.MODEL_KW() != null)
                            ? subCtx.MODEL_KW().getText()
                            : subCtx.VAR_REF().getText();

                    // Als de prefix overeenkomt met de loop-variabele (bijv. @user)
                    if (prefix.equals("@" + iteratorName)) {
                        Object val = resolveProperty(item, subCtx.ID().getText());
                        return val != null ? String.valueOf(val) : "";
                    }
                    // Anders gebruik de normale model-zoektocht
                    return super.visitModelProperty(subCtx);
                }

                @Override
                public String visitModelBase(BasicJavaParser.ModelBaseContext subCtx) {
                    String prefix = (subCtx.MODEL_KW() != null)
                            ? subCtx.MODEL_KW().getText()
                            : subCtx.VAR_REF().getText();

                    if (prefix.equals("@" + iteratorName)) return String.valueOf(item);
                    return super.visitModelBase(subCtx);
                }
            };
            sb.append(subRenderer.visit(ctx.template()));
        }
        return sb.toString();
    }

    private Object visitForCollection(BasicJavaParser.ExprContext expr) {
        if (expr instanceof BasicJavaParser.ModelBaseContext) return this.model;
        if (expr instanceof BasicJavaParser.ModelPropertyContext) {
            return resolveProperty(this.model, ((BasicJavaParser.ModelPropertyContext) expr).ID().getText());
        }
        return null;
    }

    @Override
    public String visitText(BasicJavaParser.TextContext ctx) {
        return ctx.getText();
    }

    private Object resolveProperty(Object obj, String memberName) {
        if (obj == null) return null;
        Class<?> clazz = obj.getClass();

        String[] lookupNames = {
                memberName,
                "get" + memberName.substring(0, 1).toUpperCase() + memberName.substring(1),
                "is" + memberName.substring(0, 1).toUpperCase() + memberName.substring(1)
        };

        for (String name : lookupNames) {
            try {
                Method method = clazz.getMethod(name);
                return method.invoke(obj);
            } catch (Exception ignored) {}
        }

        try {
            Field field = clazz.getField(memberName);
            return field.get(obj);
        } catch (Exception e) {
            return null;
        }
    }
}