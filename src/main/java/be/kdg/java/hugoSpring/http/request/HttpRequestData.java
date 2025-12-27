package be.kdg.java.hugoSpring.http.request;


import java.util.Map;

public record HttpRequestData(String method, String path, String protocol, Map<String,String> headers, String body) {
}

