package be.kdg.java.hugoSpring.http.routing;

import be.kdg.java.hugoSpring.http.request.BodyParser;
import be.kdg.java.hugoSpring.http.response.HttpResponse;
import be.kdg.java.hugoSpring.http.request.UrlParser;
import be.kdg.java.hugoSpring.http.enums.HttpCode;
import be.kdg.java.hugoSpring.routing.RouteEntry;
import be.kdg.java.hugoSpring.routing.RouteEntryMatch;
import be.kdg.java.hugoSpring.routing.Routes;

import java.io.UnsupportedEncodingException;
import java.util.Map;

public class RequestRouter {
    
    private final Routes routes;
    private final UrlParser urlParser;

    public RequestRouter(Routes routes, UrlParser urlParser) {
        this.routes = routes;
        this.urlParser = urlParser;
    }

    public HttpResponse route(String path, String body) throws UnsupportedEncodingException {
        // Parse URL
        String[] urlParts = urlParser.splitPathAndQuery(path);

        String requestPath = urlParts[0];
        Map<String, String> queryParams = urlParser.parseQueryString(urlParts.length > 1 ? urlParts[1] : "");
        Map<String,String> bodyParams = BodyParser.parseFormData(body);

        // Find matching route
        RouteEntryMatch match = routes.findRouteEntryFromPath(requestPath);
        if (match == null) {
            return createErrorResponse(HttpCode.NOT_FOUND, 
                "Route not found: " + requestPath);
        }

        // Execute controller method
        RouteEntry route = match.route();
        Map<String, String> pathParams = urlParser.decodeMap(match.pathParams());
        
        HttpResponse response = route.executeMethod(pathParams, queryParams,bodyParams);
        
        if (response == null) {
            return createErrorResponse(HttpCode.INTERNAL_SERVER_ERROR,
                "Controller returned null");
        }

        return response;
    }

    private HttpResponse createErrorResponse(HttpCode statusCode, String message) {
        return HttpResponse.builder()
                .statusCode(statusCode)
                .body(message)
                .header("Content-Type", "text/plain");
    }
}

