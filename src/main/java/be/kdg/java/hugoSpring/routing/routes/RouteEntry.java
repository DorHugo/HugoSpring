package be.kdg.java.hugoSpring.routing.routes;

import be.kdg.java.hugoSpring.http.response.HttpResponse;
import be.kdg.java.hugoSpring.routing.MethodInvoker;
import be.kdg.java.hugoSpring.routing.ParameterResolver;
import be.kdg.java.hugoSpring.routing.PathMatcher;

import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class RouteEntry {
    private final Object controllerInstance;
    private final Method method;
    private final String fullPath;
    private final String httpMethod;
    private final List<String> pathVariables;

    private final PathMatcher pathMatcher;
    private final ParameterResolver parameterResolver;
    private final MethodInvoker methodInvoker;

    public RouteEntry(Object controllerInstance, Method method, String fullPath, String httpMethod) {
        this.controllerInstance = controllerInstance;
        this.method = method;
        this.fullPath = fullPath;
        this.httpMethod = httpMethod;

        this.pathMatcher = new PathMatcher();
        this.pathVariables = pathMatcher.extractVariables(fullPath);

        this.parameterResolver = new ParameterResolver();
        this.methodInvoker = new MethodInvoker();
    }


    public Map<String, String> match(String requestPath) {
        return pathMatcher.match(fullPath, requestPath);
    }


    public HttpResponse executeMethod(
            Map<String, String> pathParams,
            Map<String, String> queryParams,
            Map<String, String> bodyParams) {
        try {
            // Bind parameters with the right Annotated object
            Object[] args = parameterResolver.resolveParameters(
                    method.getParameters(),
                    pathParams,
                    queryParams,
                    bodyParams
            );

            // Invoke the method on the controller instance with the resolved arguments
            Object result = methodInvoker.invoke(
                    controllerInstance,
                    method,
                    args
            );

            return result instanceof HttpResponse response ? response : null;

        } catch (Exception e) {
            e.fillInStackTrace();
            return null;
        }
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

    public Method getMethod() {
        return method;
    }
    public String getHttpMethod() {
        return httpMethod;
    }
}
