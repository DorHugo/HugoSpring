package be.kdg.java.hugoSpring.http.routing;

import be.kdg.java.hugoSpring.http.response.HttpResponse;
import be.kdg.java.hugoSpring.http.rendering.ViewTemplateRenderer;
import be.kdg.java.hugoSpring.http.enums.HttpCode;

public class ResponseBuilder {
    
    private final ViewTemplateRenderer templateRenderer;

    public ResponseBuilder(ViewTemplateRenderer templateRenderer) {
        this.templateRenderer = templateRenderer;
    }

    public HttpResponse buildViewResponse(String viewName, Object model, HttpCode statusCode) throws Exception {
        String renderedHtml = templateRenderer.render(viewName, model);
        
        return HttpResponse.builder()
                .statusCode(statusCode)
                .body(renderedHtml)
                .header("Content-Type", "text/html");
    }

    public HttpResponse buildErrorResponse(HttpCode statusCode, String message) {
        return HttpResponse.builder()
                .statusCode(statusCode)
                .body(message)
                .header("Content-Type", "text/plain");
    }
}

