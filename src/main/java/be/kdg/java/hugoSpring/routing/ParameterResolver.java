package be.kdg.java.hugoSpring.routing;

import be.kdg.java.hugoSpring.annotations.HugoPathParam;
import be.kdg.java.hugoSpring.annotations.HugoQuery;
import be.kdg.java.hugoSpring.annotations.HugoRequestParam;

import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.Map;

public class ParameterResolver {
    
    private final TypeConverter typeConverter = new TypeConverter();

    public Object[] resolveParameters(Parameter[] methodParams,
                                      Map<String, String> pathParams,
                                      Map<String, String> queryParams,
                                      Map<String, String> bodyParams) {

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
        }

        // Check @HugoParam annotation for path variables
        HugoPathParam paramAnn = param.getAnnotation(HugoPathParam.class);
        if (paramAnn != null) {
            stringValue = pathParams.get(paramAnn.value());
        }

        HugoRequestParam requestAnn = param.getAnnotation(HugoRequestParam.class);
        if (requestAnn != null) {
            stringValue = bodyParams.get(requestAnn.value());
        }

        // Fallback: try parameter name as path variable
        if (stringValue == null) {
            stringValue = pathParams.get(param.getName());
        }

        // Convert to target type
        return typeConverter.convert(stringValue, param.getType());
    }
}

