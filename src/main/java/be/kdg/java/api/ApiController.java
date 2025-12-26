package be.kdg.java.api;


import be.kdg.java.annotations.HugoController;
import be.kdg.java.annotations.HugoGet;
import be.kdg.java.http.HttpResponse;
import be.kdg.java.http.enums.HttpCode;

@HugoController("/api/hugos")
public class ApiController {
    public ApiController() {
    }

    @HugoGet("/LetsGo")
    public HttpResponse GetHgo() {
        User user = new User("Hugo", true);

        return HttpResponse.builder()
                .statusCode(HttpCode.OK)
                .view("testmodel")
                .model(user);
    }
}
