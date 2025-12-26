package be.kdg.java.hugoSpring.routing;

import be.kdg.java.hugoSpring.http.response.HttpResponse;

import java.lang.reflect.Method;

public class MethodInvoker {
    public Object invoke(Class<?> controller, Method method, Object[] args) throws Exception {
        // Create controller instance
        Object instance = controller.getDeclaredConstructor().newInstance();
        
        // Make method accessible (handles private methods)
        method.setAccessible(true);
        
        // Invoke method
        return method.invoke(instance, args);
    }

    public HttpResponse invokeAndGetResponse(Class<?> controller, Method method, Object[] args) {
        try {
            Object result = invoke(controller, method, args);
            
            if (result instanceof HttpResponse) {
                return (HttpResponse) result;
            }
            
            // Method returned non-HttpResponse type
            return null;
            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

