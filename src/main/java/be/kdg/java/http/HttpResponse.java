package be.kdg.java.http;

import be.kdg.java.http.enums.HttpCode;

import java.util.Map;
import java.util.Collections;

public record HttpResponse(
        String protocolVersion,
        HttpCode statusCode,
        String statusMessage,
        Map<String, String> headers,
        String body
) {
    public HttpResponse {
        headers = Collections.unmodifiableMap(headers);
    }

    public String toRawString() {
        StringBuilder response = new StringBuilder();

        response.append(protocolVersion).append(" ")
                .append(statusCode.getCode()).append(" ")
                .append(statusMessage).append("\r\n");

        for (Map.Entry<String, String> header : headers.entrySet()) {
            response.append(header.getKey()).append(": ").append(header.getValue()).append("\r\n");
        }

        response.append("\r\n");

        if (body != null && !body.isEmpty()) {
            response.append(body);
        }

        return response.toString();
    }
}