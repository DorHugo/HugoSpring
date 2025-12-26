package be.kdg.java.hugoSpring.routing;

import be.kdg.java.hugoSpring.annotations.HugoParam;
import be.kdg.java.hugoSpring.annotations.HugoQuery;

import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.Map;

public class ParameterResolver {
    
    private final TypeConverter typeConverter = new TypeConverter();

    public Object[] resolveParameters(Parameter[] methodParams, 
                                      Map<String, String> pathParams, 
                                      Map<String, String> queryParams) {
        return Arrays.stream(methodParams)
                .map(p -> resolveParameter(p, pathParams, queryParams))
                .toArray();
    }

    private Object resolveParameter(Parameter param, 
                                    Map<String, String> pathParams, 
                                    Map<String, String> queryParams) {
        String stringValue = null;

        // Check @HugoQuery annotation
        HugoQuery queryAnn = param.getAnnotation(HugoQuery.class);
        if (queryAnn != null) {
            stringValue = queryParams.get(queryAnn.value());
        }

        // Check @HugoParam annotation for path variables
        HugoParam paramAnn = param.getAnnotation(HugoParam.class);
        if (paramAnn != null) {
            stringValue = pathParams.get(paramAnn.value());
        }

        // Fallback: try parameter name as path variable
        if (stringValue == null) {
            stringValue = pathParams.get(param.getName());
        }

        // Convert to target type
        return typeConverter.convert(stringValue, param.getType());
    }
}

