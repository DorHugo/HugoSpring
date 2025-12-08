package be.kdg.java.routing;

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
}
