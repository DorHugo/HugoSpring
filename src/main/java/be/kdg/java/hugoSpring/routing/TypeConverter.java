package be.kdg.java.hugoSpring.routing;


public class TypeConverter {
    public Object convert(String value, Class<?> targetType) {
        if (value == null) {
            // Return default values for primitive types
            if (targetType == int.class) return 0;
            if (targetType == boolean.class) return false;
            if (targetType == long.class) return 0L;
            if (targetType == double.class) return 0.0;
            if (targetType == float.class) return 0.0f;
            if (targetType == byte.class) return (byte) 0;
            if (targetType == short.class) return (short) 0;
            if (targetType == char.class) return '\0';
            return null; // For wrapper types and String
        }
        
        if (targetType == String.class) {
            return value;
        }
        
        if (targetType == int.class || targetType == Integer.class) {
            return Integer.parseInt(value);
        }
        
        if (targetType == boolean.class || targetType == Boolean.class) {
            return Boolean.parseBoolean(value);
        }
        
        if (targetType == long.class || targetType == Long.class) {
            return Long.parseLong(value);
        }
        
        if (targetType == double.class || targetType == Double.class) {
            return Double.parseDouble(value);
        }
        
        if (targetType == float.class || targetType == Float.class) {
            return Float.parseFloat(value);
        }
        
        return value;
    }
}

