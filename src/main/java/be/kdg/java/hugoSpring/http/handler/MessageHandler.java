package be.kdg.java.hugoSpring.http.handler;

import be.kdg.java.hugoSpring.http.enums.HttpCode;
import be.kdg.java.hugoSpring.http.rendering.ViewTemplateRenderer;
import be.kdg.java.hugoSpring.http.request.UrlParser;
import be.kdg.java.hugoSpring.http.response.HttpResponse;
import be.kdg.java.hugoSpring.http.response.HttpResponseFormatter;
import be.kdg.java.hugoSpring.http.routing.RequestRouter;
import be.kdg.java.hugoSpring.http.routing.ResponseBuilder;
import be.kdg.java.hugoSpring.routing.Routes;

/**
 * REFACTORED - Follows SRP
 * SINGLE RESPONSIBILITY: Orchestrate HTTP request handling
 * Reason to change: Request handling flow logic changes
 *
 * Delegates to:
 * - RequestRouter: Route request to controller
 * - ViewTemplateRenderer: Render template views
 * - ResponseBuilder: Build HTTP responses
 * - HttpResponseFormatter: Format response to HTTP string
 */
public class MessageHandler {

    private final RequestRouter requestRouter;
    private final ViewTemplateRenderer templateRenderer;
    private final ResponseBuilder responseBuilder;
    private final HttpResponseFormatter responseFormatter;

    public MessageHandler() {
        UrlParser urlParser = new UrlParser();
        Routes routes = new Routes();

        this.requestRouter = new RequestRouter(routes, urlParser);
        this.templateRenderer = new ViewTemplateRenderer();
        this.responseBuilder = new ResponseBuilder(templateRenderer);
        this.responseFormatter = new HttpResponseFormatter();
    }

    public String handleMessage(String path) {
        try {
            // 1. Route request to controller
            HttpResponse response = requestRouter.route(path);

            // 2. If view needed, render it
            if (response.getView() != null && !response.getView().isBlank()) {
                response = responseBuilder.buildViewResponse(response.getView(), response.getModel());
            }

            // 3. Format to HTTP response string
            return responseFormatter.format(response);

        } catch (Exception e) {
            HttpResponse errorResponse = responseBuilder.buildErrorResponse(
                HttpCode.INTERNAL_SERVER_ERROR,
                "Request processing failed: " + e.getMessage()
            );
            return responseFormatter.format(errorResponse);
        }
    }
}


