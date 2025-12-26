package be.kdg.java.http.routing;

import be.kdg.java.http.response.HttpResponse;
import be.kdg.java.http.rendering.ViewTemplateRenderer;
import be.kdg.java.http.enums.HttpCode;

public class ResponseBuilder {
    
    private final ViewTemplateRenderer templateRenderer;

    public ResponseBuilder(ViewTemplateRenderer templateRenderer) {
        this.templateRenderer = templateRenderer;
    }

    public HttpResponse buildViewResponse(String viewName, Object model) throws Exception {
        String renderedHtml = templateRenderer.render(viewName, model);
        
        return HttpResponse.builder()
                .statusCode(HttpCode.OK)
                .body(renderedHtml)
                .header("Content-Type", "text/html");
    }

    public HttpResponse buildErrorResponse(HttpCode statusCode, String message) {
        return HttpResponse.builder()
                .statusCode(statusCode)
                .body(message)
                .header("Content-Type", "text/plain");
    }

    public HttpResponse buildEmptyResponse() {
        return HttpResponse.builder()
                .statusCode(HttpCode.OK)
                .body("")
                .header("Content-Type", "text/plain");
    }
}

