package be.kdg.java.hugoSpring.parser;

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
            if (result != null) {
                sb.append(result);
            }
        }
        return sb.toString();
    }

    @Override
    public String visitModelBase(BasicJavaParser.ModelBaseContext ctx) {
        return model != null ? String.valueOf(model) : "";
    }

    @Override
    public String visitModelProperty(BasicJavaParser.ModelPropertyContext ctx) {
        String propertyName = ctx.ID().getText();
        Object value = resolveProperty(model, propertyName);

        return value != null ? String.valueOf(value) : "[Property " + propertyName + " not found]";
    }

    @Override
    public String visitText(BasicJavaParser.TextContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitIfStatement(BasicJavaParser.IfStatementContext ctx) {
        // 1. Evalueer de expressie (bijv. @model.isAdmin)
        String conditionResult = visit(ctx.expr());
        boolean isTrue = "true".equalsIgnoreCase(conditionResult);

        if (isTrue) {
            // Render het eerste template blok (het IF blok)
            return visit(ctx.template(0));
        } else if (ctx.ELSE_KW() != null) {
            // Als er een @else is, render het tweede template blok
            return visit(ctx.template(1));
        }

        return "";
    }

    private Object resolveProperty(Object obj, String memberName) {
        if (obj == null) return null;
        try {
            Method method = obj.getClass().getMethod(memberName);
            return method.invoke(obj);
        } catch (Exception e) {
            try {
                Field field = obj.getClass().getField(memberName);
                return field.get(obj);
            } catch (Exception ex) {
                return "[Error: '" + memberName + "' not found]";
            }
        }
    }
}