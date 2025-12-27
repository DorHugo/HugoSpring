package be.kdg.java.hugoSpring.http.enums;

public enum ContentType {
    TEXT_HTML("text/html"),
    TEXT_PLAIN("text/plain"),
    TEXT_CSS("text/css"),
    APPLICATION_JSON("application/json"),
    APPLICATION_XML("application/xml"),
    APPLICATION_FORM_URLENCODED("application/x-www-form-urlencoded"),
    MULTIPART_FORM_DATA("multipart/form-data"),
    IMAGE_PNG("image/png"),
    IMAGE_JPEG("image/jpeg");

    private final String value;

    ContentType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }

    public static ContentType fromString(String text) {
        if (text == null) return null;
        String baseType = text.split(";")[0].trim();
        for (ContentType type : ContentType.values()) {
            if (type.value.equalsIgnoreCase(baseType)) {
                return type;
            }
        }
        return null;
    }
}
