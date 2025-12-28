package be.kdg.java.hugoSpring.http.routing;

import be.kdg.java.hugoSpring.http.enums.ContentType;
import be.kdg.java.hugoSpring.http.enums.HttpCode;
import be.kdg.java.hugoSpring.http.request.BodyParser;
import be.kdg.java.hugoSpring.http.request.UrlParser;
import be.kdg.java.hugoSpring.http.response.HttpResponse;
import be.kdg.java.hugoSpring.routing.routes.RouteEntryMatch;
import be.kdg.java.hugoSpring.routing.routes.Routes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class RequestRouter {
    private static final Logger logger = LoggerFactory.getLogger(RequestRouter.class);

    private final Routes routes;
    private final UrlParser urlParser;

    public RequestRouter(Routes routes, UrlParser urlParser) {
        this.routes = routes;
        this.urlParser = urlParser;
    }

    public HttpResponse route(String path, String body, Map<String, String> headers, String method) {
        // Split URL into path and query parameters
        String[] urlParts = urlParser.splitPathAndQuery(path);
        String requestPath = urlParts[0];

        // Find a matching route
        logger.info("Find matching route for: {}",requestPath);
        RouteEntryMatch match = routes.findRouteEntryFromPath(requestPath,method);

        // If no route found, return 404 response
        if (match == null) {
            logger.error("No matching found for route: {}",requestPath);
            return createErrorResponse(HttpCode.NOT_FOUND,
                    "Route not found: " + requestPath,"NotFound");
        }

        // Parse query parameters if length > 1
        Map<String, String> queryParams = urlParser.parseQueryString(urlParts.length > 1 ? urlParts[1] : null);

        // Parse body parameters based on Content-Type
        Map<String, String> bodyParams = Map.of();
        if (body != null && !body.isEmpty()) {
            String contentTypeRaw = headers.get("Content-Type");
            ContentType contentType = ContentType.fromString(contentTypeRaw);

            // Parse form data
            if (contentType == ContentType.APPLICATION_FORM_URLENCODED) {
                logger.info("Parsing body as form data");
                bodyParams = BodyParser.parseFormData(body);
                logger.info("Parsed body parameters: [{}] ", bodyParams);
            }
            //Could support more content types here (e.g., JSON) in the future
        }

        // Uncode Path params to remove %20 with space, etc.
        Map<String, String> pathParams = urlParser.decodeMap(match.pathParams());

        // Execute the matched route's method
        logger.info("Executing controller method: {}", match.route().getMethod().getName());
        HttpResponse response = match.route().executeMethod(pathParams, queryParams,bodyParams);

        // If the controller method returned null, return 500 response
        if (response == null) {
            logger.error("Controller returned NULL: {}", match.route().getMethod().getName());
            return createErrorResponse(HttpCode.INTERNAL_SERVER_ERROR,
                "Controller returned null","ControllerNull");
        }

        logger.info("Successfully executed controller method: {}", match.route().getMethod().getName());
        logger.info("Successfully executed controller with status code: {} {}", response.getStatusCode().getCode(), response.getStatusCode().getMessage());
        return response;
    }

    private HttpResponse createErrorResponse(HttpCode statusCode, String message,String view) {
        return HttpResponse.builder()
                .statusCode(statusCode)
                .body(message)
                .view(view);
    }
}

