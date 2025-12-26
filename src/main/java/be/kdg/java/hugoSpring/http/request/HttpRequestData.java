package be.kdg.java.hugoSpring.http.request;


public record HttpRequestData(String method, String path, String protocol, String headers,String body) {
}

