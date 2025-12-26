package be.kdg.java.hugoSpring.http.request;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class UrlParser {

    public String[] splitPathAndQuery(String fullPath) {
        return fullPath.split("\\?", 2);
    }

    public Map<String, String> parseQueryString(String query) {
        Map<String, String> map = new HashMap<>();
        if (query == null || query.isBlank()) {
            return map;
        }

        for (String param : query.split("&")) {
            String[] keyValue = param.split("=", 2);
            String key = keyValue[0];
            String value = keyValue.length > 1 ? URLDecoder.decode(keyValue[1], StandardCharsets.UTF_8) : "";
            map.put(key, value);
        }
        return map;
    }

    public Map<String, String> decodeMap(Map<String, String> map) {
        Map<String, String> decoded = new HashMap<>();
        for (var entry : map.entrySet()) {
            decoded.put(entry.getKey(), 
                       URLDecoder.decode(entry.getValue(), StandardCharsets.UTF_8));
        }
        return decoded;
    }
}

