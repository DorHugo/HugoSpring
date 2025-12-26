package be.kdg.java.api;


import be.kdg.java.hugoSpring.annotations.*;
import be.kdg.java.hugoSpring.http.enums.HttpCode;
import be.kdg.java.hugoSpring.http.response.HttpResponse;

@HugoController("/api/user")
public class UserController {
    public UserController() {
    }

    @HugoGet("/{id}")
    public HttpResponse getUser(@HugoPathParam("id") int id) {
        User user = new User(id,"admin", true);

        return HttpResponse.builder()
                .statusCode(HttpCode.OK)
                .view("userView")
                .model(user);
    }

    @HugoGet("/add")
    public HttpResponse getAddUserView() {
        User user = new User(1,"admin", true);

        return HttpResponse.builder()
                .statusCode(HttpCode.OK)
                .view("AddUser")
                .model(user);
    }

    @HugoPost("/")
    public HttpResponse postNewUser(@HugoRequestParam("id") int id,
                                    @HugoRequestParam("name") String username,
                                    @HugoRequestParam("admin") boolean isAdmin) {

        User user = new User(id,username, isAdmin);
        return  HttpResponse.builder()
            .statusCode(HttpCode.CREATED)
                .view("testmodel")
                .model(user);
    }
}