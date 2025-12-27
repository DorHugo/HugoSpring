package be.kdg.java.hugoSpring.http.enums;

public enum HeaderType {
    // Request Headers
    ACCEPT("Accept"),
    ACCEPT_ENCODING("Accept-Encoding"),
    AUTHORIZATION("Authorization"),
    HOST("Host"),
    USER_AGENT("User-Agent"),

    // Response Headers
    CONTENT_TYPE("Content-Type"),
    CONTENT_LENGTH("Content-Length"),
    SERVER("Server"),
    LOCATION("Location"),
    SET_COOKIE("Set-Cookie"),

    // General Headers
    CACHE_CONTROL("Cache-Control"),
    CONNECTION("Connection"),
    DATE("Date");

    private final String value;

    HeaderType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}
