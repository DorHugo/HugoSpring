package be.kdg.java.hugoSpring.routing;

import be.kdg.java.hugoSpring.http.response.HttpResponse;

import java.lang.reflect.Method;

public class MethodInvoker {
    public Object invoke(Object controllerInstance, Method method, Object[] args) throws Exception {
        method.setAccessible(true);
        return method.invoke(controllerInstance, args);
    }
}

