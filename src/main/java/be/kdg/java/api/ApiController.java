package be.kdg.java.api;


import be.kdg.java.annotations.HugoController;
import be.kdg.java.annotations.HugoGet;
import be.kdg.java.annotations.HugoPost;
import be.kdg.java.http.HttpResponse;
import be.kdg.java.http.enums.HttpCode;

@HugoController("/api/hugos")
public class ApiController {
    public ApiController() {
    }

    @HugoGet("/LetsGo")
    public HttpResponse GetHgo(){
        return HttpResponse.builder()
                .statusCode(HttpCode.ACCEPTED)
                .body("Hello World");
    }
}
