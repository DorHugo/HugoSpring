package be.kdg.java.hugoSpring.routing;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TypeConverter {
    private static final Logger logger = LoggerFactory.getLogger(TypeConverter.class);

    public Object convert(String value, Class<?> targetType) {
        if (value == null) {
            logger.debug("Converting null value to primitive default for type {}", targetType.getSimpleName());
            return getDefaultForType(targetType);
        }
        
        logger.debug("Converting value '{}' to type {}", value, targetType.getSimpleName());

        return switch (targetType) {
            case Class<?> c when c == String.class -> value;
            case Class<?> c when c == int.class || c == Integer.class -> Integer.parseInt(value);
            case Class<?> c when c == boolean.class || c == Boolean.class -> Boolean.parseBoolean(value);
            case Class<?> c when c == long.class || c == Long.class -> Long.parseLong(value);
            case Class<?> c when c == double.class || c == Double.class -> Double.parseDouble(value);
            case Class<?> c when c == float.class || c == Float.class -> Float.parseFloat(value);
            case Class<?> c when c == byte.class -> Byte.parseByte(value);
            case Class<?> c when c == short.class || c == Short.class -> Short.parseShort(value);
            case Class<?> c when c == char.class || c == Character.class ->
                value.length() > 0 ? value.charAt(0) : '\0';
            default -> {
                logger.warn("No converter found for type {}, returning value as string", targetType.getSimpleName());
                yield value;
            }
        };
    }

    private Object getDefaultForType(Class<?> type) {
        return switch (type) {
            case Class<?> c when c == int.class -> 0;
            case Class<?> c when c == boolean.class -> false;
            case Class<?> c when c == long.class -> 0L;
            case Class<?> c when c == double.class -> 0.0;
            case Class<?> c when c == float.class -> 0.0f;
            case Class<?> c when c == byte.class -> (byte) 0;
            case Class<?> c when c == short.class -> (short) 0;
            case Class<?> c when c == char.class -> '\0';
            default -> null;
        };
    }
}

