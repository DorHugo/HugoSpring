package be.kdg.java.hugoSpring.routing;

import be.kdg.java.hugoSpring.http.response.HttpResponse;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class RouteEntry {
    private final Object controllerInstance;
    private final Method method;
    private final String fullPath;
    private final List<String> pathVariables;

    private final PathMatcher pathMatcher;
    private final ParameterResolver parameterResolver;
    private final MethodInvoker methodInvoker;

    public RouteEntry(Object controllerInstance, Method method, String fullPath) {
        this.controllerInstance = controllerInstance;
        this.method = method;
        this.fullPath = fullPath;

        this.pathMatcher = new PathMatcher();
        this.pathVariables = pathMatcher.extractVariables(fullPath);

        this.parameterResolver = new ParameterResolver();
        this.methodInvoker = new MethodInvoker();
    }


    public Map<String, String> match(String requestPath) {
        return pathMatcher.match(fullPath, requestPath);
    }


    public HttpResponse executeMethod(Map<String, String> pathParams, Map<String, String> queryParams, Map<String, String> bodyParams) {
        try {
            Object[] args = parameterResolver.resolveParameters(
                    method.getParameters(),
                    pathParams,
                    queryParams,
                    bodyParams
            );

            Object result = methodInvoker.invoke(
                    (Class<?>) controllerInstance,
                    method,
                    args
            );

            return result instanceof HttpResponse ? (HttpResponse) result : null;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Object getControllerInstance() {
        return controllerInstance;
    }

    public Method getMethod() {
        return method;
    }

    public String getFullPath() {
        return fullPath;
    }

    public List<String> getPathVariables() {
        return Collections.unmodifiableList(pathVariables);
    }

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
