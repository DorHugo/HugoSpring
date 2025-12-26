package be.kdg.java.api;


import be.kdg.java.annotations.HugoController;
import be.kdg.java.annotations.HugoGet;
import be.kdg.java.annotations.HugoParam;
import be.kdg.java.http.HttpResponse;
import be.kdg.java.http.enums.HttpCode;

@HugoController("/api/hugos")
public class ApiController {
    public ApiController() {
    }

    @HugoGet("/LetsGo/{name}/ilove/{cocks}")
    public HttpResponse GetHgo(@HugoParam("name") String sup,@HugoParam("cocks") String lol) {
        User user = new User((lol+sup), true);

        return HttpResponse.builder()
                .statusCode(HttpCode.OK)
                .view("testmodel")
                .model(user);
    }
}
