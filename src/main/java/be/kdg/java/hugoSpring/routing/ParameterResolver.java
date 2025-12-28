package be.kdg.java.hugoSpring.routing;

import be.kdg.java.hugoSpring.annotations.HugoPathParam;
import be.kdg.java.hugoSpring.annotations.HugoQuery;
import be.kdg.java.hugoSpring.annotations.HugoRequestParam;

import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ParameterResolver {
    
    private static final Logger log = LoggerFactory.getLogger(ParameterResolver.class);
    private final TypeConverter typeConverter = new TypeConverter();

    public Object[] resolveParameters(Parameter[] methodParams,
                                      Map<String, String> pathParams,
                                      Map<String, String> queryParams,
                                      Map<String, String> bodyParams) {

        if (methodParams == null || methodParams.length == 0) return new Object[0];

        if (log.isDebugEnabled()) {
            log.debug("Resolving {} parameters with pathParams={}, queryParams={}, bodyParamsKeys={}", methodParams.length, pathParams, queryParams, bodyParams != null ? bodyParams.keySet() : null);
        }

        return Arrays.stream(methodParams)
                .map(p -> resolveParameter(p, pathParams, queryParams,bodyParams))
                .toArray();
    }

    private Object resolveParameter(Parameter param,
                                    Map<String, String> pathParams,
                                    Map<String, String> queryParams,
                                    Map<String, String> bodyParams) {
        String stringValue = null;

        // Check @HugoQuery annotation
        HugoQuery queryAnn = param.getAnnotation(HugoQuery.class);
        if (queryAnn != null) {
            stringValue = queryParams.get(queryAnn.value());
            log.debug("Resolved parameter {} from query param {} -> {}", param.getName(), queryAnn.value(), stringValue);
        }

        // Check @HugoParam annotation for path variables
        HugoPathParam paramAnn = param.getAnnotation(HugoPathParam.class);
        if (paramAnn != null) {
            stringValue = pathParams.get(paramAnn.value());
            log.debug("Resolved parameter {} from path param {} -> {}", param.getName(), paramAnn.value(), stringValue);
        }

        HugoRequestParam requestAnn = param.getAnnotation(HugoRequestParam.class);
        if (requestAnn != null) {
            stringValue = bodyParams.get(requestAnn.value());
            log.debug("Resolved parameter {} from body param {} -> {}", param.getName(), requestAnn.value(), stringValue);
        }

        // Fallback: try parameter name as path variable
        if (stringValue == null) {
            stringValue = pathParams.get(param.getName());
            log.debug("Fallback resolved parameter {} from path by name -> {}", param.getName(), stringValue);
        }

        // Convert to target type
        try {
            Object converted = typeConverter.convert(stringValue, param.getType());
            log.debug("Converted parameter {} value {} to type {} -> {}", param.getName(), stringValue, param.getType().getName(), converted);
            return converted;
        } catch (Exception ex) {
            log.warn("Failed to convert parameter {} value {} to type {}", param.getName(), stringValue, param.getType().getName());
            throw ex;
        }
    }
}
