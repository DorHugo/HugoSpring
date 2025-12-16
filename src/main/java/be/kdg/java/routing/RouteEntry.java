package be.kdg.java.routing;

import be.kdg.java.http.HttpResponse;

import java.lang.reflect.Method;
import java.util.Map;

public class RouteEntry {
    private final Object controllerInstance;
    private final Method method;
    private final String fullPath;
    private final Map<String,String> pathVariabels;

    public RouteEntry(Object controllerInstance, Method method, String fullPath, Map<String, String> pathVariabels) {
        this.controllerInstance = controllerInstance;
        this.method = method;
        this.fullPath = fullPath;
        this.pathVariabels = pathVariabels;
    }

    public Object getControllerInstance() { return controllerInstance; }
    public Method getMethod() { return method; }
    public String getFullPath() { return fullPath; }

    @Override
    public String toString() {
        return "RouteEntry{" +
                "controllerInstance=" + controllerInstance +
                ", method=" + method +
                ", fullPath='" + fullPath + '\'' +
                '}';
    }


    public HttpResponse executeMethod() {
        try {
            Object controller = controllerInstance;
            if (controller instanceof Class<?>) {
                controller = ((Class<?>) controller).getDeclaredConstructor().newInstance();
            }
            method.setAccessible(true);

            Object result = method.invoke(controller);

            if (result instanceof HttpResponse) {
                return (HttpResponse) result;
            }

            return null;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
