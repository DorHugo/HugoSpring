package be.kdg.java.hugoSpring.http.response;


import java.util.Map;

public class HttpResponseFormatter {
    public String format(HttpResponse response) {
        StringBuilder httpResponse = new StringBuilder();

        httpResponse.append(response.getProtocolVersion()).append(" ")
                .append(response.getStatusCode().getCode()).append(" ")
                .append(response.getStatusMessage()).append("\r\n");

        for (Map.Entry<String, String> header : response.getHeaders().entrySet()) {
            httpResponse.append(header.getKey()).append(": ")
                    .append(header.getValue()).append("\r\n");
        }

        httpResponse.append("\r\n");

        if (response.getBody() != null && !response.getBody().isEmpty()) {
            httpResponse.append(response.getBody());
        }

        return httpResponse.toString();
    }
}

