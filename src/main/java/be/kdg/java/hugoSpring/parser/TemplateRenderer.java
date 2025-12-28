package be.kdg.java.hugoSpring.parser;

import be.kdg.java.hugoSpring.parser.generated.HugoSpringBaseVisitor;
import be.kdg.java.hugoSpring.parser.generated.HugoSpringParser;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class TemplateRenderer extends HugoSpringBaseVisitor<String> {
    private final Object model;
    private final Map<String, Object> localVariables = new HashMap<>();

    public TemplateRenderer(Object model) {
        this.model = model;
    }

    @Override
    public String visitTemplate(HugoSpringParser.TemplateContext ctx) {
        if (ctx.children == null) return "";

        StringBuilder sb = new StringBuilder();
        for (var child : ctx.children) {
            String result = visit(child);
            if (result != null) sb.append(result);
        }
        return sb.toString();
    }

    @Override
    public String visitModelProperty(HugoSpringParser.ModelPropertyContext ctx) {
        String prefix = (ctx.MODEL() != null) ? ctx.MODEL().getText() : ctx.VAR_REF().getText();
        String propertyName = ctx.ID().getText();

        Object target = localVariables.getOrDefault(prefix.replace("@", ""), model);

        if ("@model".equals(prefix)) target = this.model;

        return Optional.ofNullable(resolveProperty(target, propertyName))
                .map(String::valueOf)
                .orElse("");
    }

    @Override
    public String visitModelBase(HugoSpringParser.ModelBaseContext ctx) {
        String prefix = (ctx.MODEL() != null) ? ctx.MODEL().getText() : ctx.VAR_REF().getText();
        Object target = localVariables.getOrDefault(prefix.replace("@", ""), model);

        return target != null ? String.valueOf(target) : "";
    }

    @Override
    public String visitIfStatement(HugoSpringParser.IfStatementContext ctx) {
        String conditionResult = visit(ctx.expr());
        if (Boolean.parseBoolean(conditionResult) || "true".equalsIgnoreCase(conditionResult)) {
            return visit(ctx.template(0));
        } else if (ctx.ELSE() != null) {
            return visit(ctx.template(1));
        }
        return "";
    }

    @Override
    public String visitForStatement(HugoSpringParser.ForStatementContext ctx) {
        String iteratorName = ctx.ID().getText();
        Object collection = visitForCollection(ctx.expr());

        if (!(collection instanceof Iterable<?> iterable)) return "";

        StringBuilder sb = new StringBuilder();
        for (Object item : iterable) {
            localVariables.put(iteratorName, item);
            sb.append(visit(ctx.template()));
            localVariables.remove(iteratorName);
        }
        return sb.toString();
    }

    private Object visitForCollection(HugoSpringParser.ExprContext expr) {
        return switch (expr) {
            case HugoSpringParser.ModelBaseContext _ -> this.model;
            case HugoSpringParser.ModelPropertyContext mpc -> resolveProperty(this.model, mpc.ID().getText());
            case null, default -> null;
        };
    }

    @Override
    public String visitText(HugoSpringParser.TextContext ctx) {
        return ctx.getText();
    }

    private Object resolveProperty(Object obj, String memberName) {
        if (obj == null) return null;

        Class<?> clazz = obj.getClass();
        String capitalized = memberName.substring(0, 1).toUpperCase() + memberName.substring(1);

        for (String name : new String[]{"get" + capitalized, "is" + capitalized, memberName}) {
            try {
                return clazz.getMethod(name).invoke(obj);
            } catch (Exception _) {
            }

            try {
                return clazz.getField(memberName).get(obj);
            } catch (Exception _) {
            }
        }
        return null;
    }
}