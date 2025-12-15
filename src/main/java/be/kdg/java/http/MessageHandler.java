package be.kdg.java.http;

import be.kdg.java.http.enums.HttpCode;
import be.kdg.java.routing.Routes;

import java.util.Map;

public class MessageHandler {
    private final Routes routes;
    public MessageHandler() {
        this.routes = new Routes();
    }
    public HttpResponse handleMessage(String path) {

        HttpCode respondseCode = routes.findAndExecute(path);

        String responseBody = "{\"id\": 1, \"naam\": \"Jan Janssen\"}";

        Map<String, String> responseHeaders = Map.of(
                "Content-Type", "application/json",
                "Content-Length", String.valueOf(responseBody.getBytes().length),
                "Connection", "close"
        );

        // De CONSTRUCTIE van het HttpResponse object
        HttpResponse succesResponse = new HttpResponse(
                "HTTP/1.1",
                respondseCode,
                respondseCode.getMessage(),
                responseHeaders,
                responseBody
        );

        return succesResponse;
    }


}
