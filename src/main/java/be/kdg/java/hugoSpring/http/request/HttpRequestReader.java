package be.kdg.java.hugoSpring.http.request;

import be.kdg.java.hugoSpring.http.enums.HeaderType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


public class HttpRequestReader {
    private static final Logger logger = LoggerFactory.getLogger(HttpRequestReader.class);

    public HttpRequestData read(BufferedReader reader) throws IOException {
        /*
         Look at first line where you can find method, path and protocol
         If null or empty throw exception
         */
        String requestLine = reader.readLine();
        if (requestLine == null || requestLine.isEmpty()) {
            logger.error("Request line is null or empty");
            throw new IOException("Empty HTTP request");
        }

        // Split the request line into method, path, and protocol
        String[] parts = requestLine.split(" ");
        if (parts.length < 2) {
            logger.error("Invalid request line format: {}", requestLine);
            throw new IOException("Invalid HTTP request format");
        }

        String method = parts[0];
        String path = parts[1];
        String protocol = parts.length > 2 ? parts[2] : "HTTP/1.1";
        logger.debug("Received {} request for path: {}", method, path);

        // Loop over the next lines(headers) and put them in a map until an empty line is found
        Map<String, String> headers = new HashMap<>();
        String line;
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            String[] headerParts = line.split(":", 2);
            if (headerParts.length == 2) {
                headers.put(headerParts[0].trim(), headerParts[1].trim());
            }
        }

        // Calculate content length if body is present
        var contentLength = 0;
        var contentLengthValue = headers.get(HeaderType.CONTENT_LENGTH.getValue());
        if (contentLengthValue != null) {
            try {
                contentLength = Integer.parseInt(contentLengthValue);
            } catch (NumberFormatException e) {
                logger.warn("Invalid Content-Length value: {}", contentLengthValue);
            }
        }

        // Read the body if content length is greater than 0
        var body = "";
        if (contentLength > 0) {
            // make a char array of exact content length
            char[] bodyChars = new char[contentLength];
            int read = reader.read(bodyChars, 0, contentLength);

            // Check if everything is read, if not body may be corrupted/incomplete
            if (read != contentLength) {
                logger.error("Could not read full request body. Expected {} bytes, got {} bytes", contentLength, read);
                throw new IOException("Could not read full request body");
            }
            body = new String(bodyChars);
            logger.debug("Request body size: {} bytes", body.length());
        }

        return new HttpRequestData(method, path, protocol, headers, body);
    }
}

