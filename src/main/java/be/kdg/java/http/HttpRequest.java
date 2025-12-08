package be.kdg.java.http;

import java.io.BufferedReader;
import java.util.Map;

public class HttpRequest {
    private String method; // GET, POST
    private String path;   // /api/hugo
    private Map<String, String> queryParams; // ?id=5
    private Map<String, String> headers;
    private String body;

    public static HttpRequest parse(BufferedReader reader) {
        return null;
    }
}
