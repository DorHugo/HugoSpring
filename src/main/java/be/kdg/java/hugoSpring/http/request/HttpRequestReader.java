package be.kdg.java.hugoSpring.http.request;

import java.io.BufferedReader;
import java.io.IOException;


public class HttpRequestReader {
    public HttpRequestData read(BufferedReader reader) throws IOException {
        StringBuilder sb = new StringBuilder();
        String line;

        // Read all header lines
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            sb.append(line).append('\n');
        }

        if (sb.isEmpty()) {
            throw new IOException("Empty HTTP request");
        }

        String requestLine = sb.toString().split("\n")[0];
        String[] parts = requestLine.split(" ");

        // Validate request line format
        if (parts.length < 2) {
            throw new IOException("Invalid HTTP request line: " + requestLine);
        }

        String method = parts[0];
        String path = parts[1];
        String protocol = parts.length > 2 ? parts[2] : "HTTP/1.1";

        return new HttpRequestData(method, path, protocol, sb.toString());
    }
}

