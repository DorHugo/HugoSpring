package be.kdg.java.hugoSpring.routing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PathMatcher {

    public Pattern buildPattern(String path) {
        String regex = path.replaceAll("\\{[^/]+}", "([^/]+)");
        return Pattern.compile("^" + regex + "$");
    }

    public List<String> extractVariables(String path) {
        List<String> vars = new ArrayList<>();
        Matcher m = Pattern.compile("\\{([^/]+)}").matcher(path);
        while (m.find()) {
            vars.add(m.group(1));
        }
        return vars;
    }

    public Map<String, String> match(String routePath, String requestPath) {
        Pattern pattern = buildPattern(routePath);
        Matcher matcher = pattern.matcher(requestPath);
        
        if (!matcher.matches()) {
            return null;
        }

        List<String> variables = extractVariables(routePath);
        Map<String, String> params = new HashMap<>();
        
        for (int i = 0; i < variables.size(); i++) {
            params.put(variables.get(i), matcher.group(i + 1));
        }
        
        return params;
    }
}

