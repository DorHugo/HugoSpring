package be.kdg.java.hugoSpring.http.request;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class BodyParser {
    private static final Logger logger = LoggerFactory.getLogger(BodyParser.class);

    public static Map<String, String> parseFormData(String body) {
        Map<String, String> formData = new HashMap<>();

        if (body == null || body.isBlank()) {
            logger.debug("Body is null or blank, returning empty map");
            return formData;
        }

        String[] pairs = body.split("&");
        for (String pair : pairs) {
            String[] keyValue = pair.split("=", 2);
            if (keyValue.length == 2) {
                String key = URLDecoder.decode(keyValue[0], StandardCharsets.UTF_8);
                String value = URLDecoder.decode(keyValue[1], StandardCharsets.UTF_8);
                formData.put(key, value);
            }
        }
        return formData;
    }
}
