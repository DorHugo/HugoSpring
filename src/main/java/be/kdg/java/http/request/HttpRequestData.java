package be.kdg.java.http.request;


public record HttpRequestData(String method, String path, String protocol, String headers) {
}

