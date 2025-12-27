package be.kdg.java.hugoSpring.routing;

import be.kdg.java.hugoSpring.http.response.HttpResponse;

import java.lang.reflect.Method;

public class MethodInvoker {
    public Object invoke(Object controllerInstance, Method method, Object[] args) throws Exception {
        method.setAccessible(true);
        return method.invoke(controllerInstance, args);
    }

    public HttpResponse invokeAndGetResponse(Object controllerInstance, Method method, Object[] args) {
        try {
            Object result = invoke(controllerInstance, method, args);

            if (result instanceof HttpResponse) {
                return (HttpResponse) result;
            }
            return null;
        } catch (Exception e) {
            e.fillInStackTrace();
            return null;
        }
    }
}

