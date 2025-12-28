package be.kdg.java.hugoSpring.routing;


import java.lang.reflect.Method;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MethodInvoker {
    private static final Logger log = LoggerFactory.getLogger(MethodInvoker.class);

    public Object invoke(Object controllerInstance, Method method, Object[] args) throws Exception {
        log.debug("Invoking method {} on {} with {} args", method.getName(), controllerInstance != null ? controllerInstance.getClass().getName() : "<null>", args != null ? args.length : 0);
        method.setAccessible(true);
        try {
            Object result = method.invoke(controllerInstance, args);
            log.debug("Method {} returned: {}", method.getName(), result);
            return result;
        } catch (Exception ex) {
            log.error("Exception while invoking {} on {}", method.getName(), controllerInstance != null ? controllerInstance.getClass().getName() : "<null>", ex);
            throw ex;
        }
    }
}
