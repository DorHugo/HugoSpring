package be.kdg.java.hugoSpring.http.handler;

import be.kdg.java.hugoSpring.http.enums.HttpCode;
import be.kdg.java.hugoSpring.http.rendering.ViewTemplateRenderer;
import be.kdg.java.hugoSpring.http.request.UrlParser;
import be.kdg.java.hugoSpring.http.response.HttpResponse;
import be.kdg.java.hugoSpring.http.response.HttpResponseFormatter;
import be.kdg.java.hugoSpring.http.routing.RequestRouter;
import be.kdg.java.hugoSpring.http.routing.ResponseBuilder;
import be.kdg.java.hugoSpring.routing.routes.Routes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class MessageHandler {
    private static final Logger logger = LoggerFactory.getLogger(MessageHandler.class);

    private final RequestRouter requestRouter;
    private final ResponseBuilder responseBuilder;
    private final HttpResponseFormatter responseFormatter;

    public MessageHandler() {
        UrlParser urlParser = new UrlParser();
        Routes routes = new Routes();

        this.requestRouter = new RequestRouter(routes, urlParser);
        this.responseBuilder = new ResponseBuilder(new ViewTemplateRenderer());
        this.responseFormatter = new HttpResponseFormatter();
    }

    public String handleMessage(String path, String body, Map<String, String> headers, String method) {
        try {
            /*
            Route the request to the appropriate controller
            get the right response
             */
            HttpResponse response = requestRouter.route(path, body, headers,method);

            // If the response contains a view, render it
            if (response.getView() != null && !response.getView().isBlank()) {
                response = responseBuilder.buildViewResponse(response.getView(), response.getModel(), response.getStatusCode());
                logger.info("Successfully rendered view: {}", response.getView());
            }

            return responseFormatter.format(response);

        } catch (Exception e) {
            logger.error("Error processing request: {}", e.getMessage());
            HttpResponse errorResponse = responseBuilder.buildErrorResponse(
                    HttpCode.INTERNAL_SERVER_ERROR,
                    "Request processing failed: " + e.getMessage());
            return responseFormatter.format(errorResponse);
        }
    }
}


