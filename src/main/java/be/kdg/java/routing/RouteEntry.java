package be.kdg.java.routing;

import be.kdg.java.annotations.HugoParam;
import be.kdg.java.http.HttpResponse;

import java.lang.reflect.Method;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RouteEntry {
    private final Object controllerInstance;
    private final Method method;
    private final String fullPath;

    private final Pattern pattern;
    private final List<String> pathVariables;

    public RouteEntry(Object controllerInstance, Method method, String fullPath) {
        this.controllerInstance = controllerInstance;
        this.method = method;
        this.fullPath = fullPath;

        this.pathVariables = extractVariables(fullPath);
        this.pattern = buildPattern(fullPath);
    }

    private Pattern buildPattern(String path) {
        String regex = path.replaceAll("\\{[^/]+}", "([^/]+)");
        return Pattern.compile("^" + regex + "$");
    }

    private List<String> extractVariables(String path) {
        List<String> vars = new ArrayList<>();
        Matcher m = Pattern.compile("\\{([^/]+)}").matcher(path);
        while (m.find()) {
            vars.add(m.group(1));
        }
        return vars;
    }

    public Map<String, String> match(String requestPath) {
        Matcher matcher = pattern.matcher(requestPath);
        if (!matcher.matches()) return null;

        Map<String, String> params = new HashMap<>();
        for (int i = 0; i < pathVariables.size(); i++) {
            params.put(pathVariables.get(i), matcher.group(i + 1));
        }
        return params;
    }

    public HttpResponse executeMethod(Map<String, String> pathParams) {
        try {
            Object controller = controllerInstance instanceof Class<?>
                    ? ((Class<?>) controllerInstance).getDeclaredConstructor().newInstance()
                    : controllerInstance;

            method.setAccessible(true);

            Object[] args = Arrays.stream(method.getParameters())
                    .map(p -> {
                        HugoParam ann = p.getAnnotation(HugoParam.class);
                        if (ann != null) return pathParams.get(ann.value());
                        return null;
                    })
                    .toArray();

            Object result = method.invoke(controller, args);

            return result instanceof HttpResponse ? (HttpResponse) result : null;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Object getControllerInstance() { return controllerInstance; }
    public Method getMethod() { return method; }
    public String getFullPath() { return fullPath; }
    public List<String> getPathVariables() { return Collections.unmodifiableList(pathVariables); }

    @Override
    public String toString() {
        return "RouteEntry{" +
                "controllerInstance=" + controllerInstance +
                ", method=" + method +
                ", fullPath='" + fullPath + '\'' +
                ", pathVariables=" + pathVariables +
                '}';
    }
}
