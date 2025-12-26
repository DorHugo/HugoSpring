package be.kdg.java.hugoSpring.http.response;

import be.kdg.java.hugoSpring.http.enums.HttpCode;

import java.util.HashMap;
import java.util.Map;

public class HttpResponse {
    private String protocolVersion = "HTTP/1.1";
    private HttpCode statusCode;
    private String statusMessage = "";
    private Map<String, String> headers = new HashMap<>();
    private String body = "";
    private String view = "";
    private Object model;

    private HttpResponse() {
    }

    public static HttpResponse builder() {
        return new HttpResponse();
    }

    // Builder methods
    public HttpResponse statusCode(HttpCode statusCode) {
        this.statusCode = statusCode;
        this.statusMessage = statusCode.getMessage();
        return this;
    }

    public HttpResponse body(String body) {
        this.body = body;
        return this;
    }

    public HttpResponse view(String view) {
        this.view = view;
        return this;
    }

    public HttpResponse model(Object model) {
        this.model = model;
        return this;
    }

    public HttpResponse protocolVersion(String protocolVersion) {
        this.protocolVersion = protocolVersion;
        return this;
    }

    public HttpResponse header(String key, String value) {
        this.headers.put(key, value);
        return this;
    }

    public HttpResponse headers(Map<String, String> headers) {
        this.headers = new HashMap<>(headers);
        return this;
    }

    // Getters
    public String getProtocolVersion() {
        return protocolVersion;
    }

    public HttpCode getStatusCode() {
        return statusCode;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public Map<String, String> getHeaders() {
        return new HashMap<>(headers);
    }

    public String getBody() {
        return body;
    }

    public String getView() {
        return view;
    }

    public Object getModel() {
        return model;
    }
}