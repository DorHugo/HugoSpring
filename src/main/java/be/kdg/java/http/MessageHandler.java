package be.kdg.java.http;

import be.kdg.java.http.enums.HttpCode;
import be.kdg.java.routing.RouteEntry;
import be.kdg.java.routing.Routes;

public class MessageHandler {
    private final Routes routes;
    public MessageHandler() {
        this.routes = new Routes();
    }
    public String handleMessage(String path) {

        RouteEntry respondseRoute = routes.findRouteEntryFromPath(path);

        if(respondseRoute == null)
            return HttpResponse.builder()
                .statusCode(HttpCode.NOT_FOUND)
                    .build();

        HttpResponse response = respondseRoute.executeMethod();

        return response.build();
    }


}
