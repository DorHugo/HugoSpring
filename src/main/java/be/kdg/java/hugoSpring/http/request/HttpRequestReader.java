package be.kdg.java.hugoSpring.http.request;

import java.io.BufferedReader;
import java.io.IOException;


public class HttpRequestReader {
    public HttpRequestData read(BufferedReader reader) throws IOException {
        StringBuilder headerBuilder = new StringBuilder();
        StringBuilder bodyBuilder = new StringBuilder();
        String line;

        // Read all header lines
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            headerBuilder.append(line).append('\n');
        }

        if (headerBuilder.isEmpty()) {
            throw new IOException("Empty HTTP request");
        }

        // Parse request line
        String requestLine = headerBuilder.toString().split("\n")[0];
        String[] parts = requestLine.split(" ");

        if (parts.length < 2) {
            throw new IOException("Invalid HTTP request line: " + requestLine);
        }

        String method = parts[0];
        String path = parts[1];
        String protocol = parts.length > 2 ? parts[2] : "HTTP/1.1";

        // Read the body if there is a Content-Length header
        int contentLength = 0;
        for (String headerLine : headerBuilder.toString().split("\n")) {
            if (headerLine.toLowerCase().startsWith("content-length:")) {
                contentLength = Integer.parseInt(headerLine.split(":")[1].trim());
                break;
            }
        }

        if (contentLength > 0) {
            char[] bodyChars = new char[contentLength];
            int read = reader.read(bodyChars, 0, contentLength);
            if (read != contentLength) {
                throw new IOException("Could not read full request body");
            }
            bodyBuilder.append(bodyChars);
        }

        return new HttpRequestData(method, path, protocol, headerBuilder.toString(), bodyBuilder.toString());
    }

}

