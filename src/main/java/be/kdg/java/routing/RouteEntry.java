package be.kdg.java.routing;

import java.lang.reflect.Method;

public class RouteEntry {
    private final Object controllerInstance;
    private final Method method;
    private final String fullPath;

    public RouteEntry(Object controllerInstance, Method method, String fullPath) {
        this.controllerInstance = controllerInstance;
        this.method = method;
        this.fullPath = fullPath;
    }

    public Object getControllerInstance() { return controllerInstance; }
    public Method getMethod() { return method; }
    public String getFullPath() { return fullPath; }
}
