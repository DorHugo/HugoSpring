package be.kdg.java.api;


import be.kdg.java.annotations.HugoController;
import be.kdg.java.annotations.HugoGet;
import be.kdg.java.annotations.HugoPost;
import be.kdg.java.http.HttpResponse;
import be.kdg.java.http.enums.HttpCode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@HugoController("/api/hugos")
public class ApiController {
    public ApiController() {
    }

    @HugoGet("/LetsGo")
    public HttpResponse GetHgo() {

        return HttpResponse.builder()
                .statusCode(HttpCode.OK)
                .view("testmodel")
                .model("Lets go boyzz")
                .header("Content-Type", "text/html");
    }
}
