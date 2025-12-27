package be.kdg.java.demo;


import be.kdg.java.hugoSpring.annotations.*;
import be.kdg.java.hugoSpring.http.enums.HttpCode;
import be.kdg.java.hugoSpring.http.response.HttpResponse;

import java.util.List;

@HugoController("/api/user")
public class UserController {
    private final userService service;
    public UserController() {
        this.service = new userService();
    }

    @HugoGet("/{id}")
    public HttpResponse getUser(@HugoPathParam("id") int id) {
        var user = service.getUser(id);

        return HttpResponse.builder()
                .statusCode(HttpCode.OK)
                .view("userView")
                .model(user);
    }

    @HugoGet("/add")
    public HttpResponse getAddUserView() {
        return HttpResponse.builder()
                .statusCode(HttpCode.OK)
                .view("AddUser");
    }

    @HugoGet("/all")
    public HttpResponse getAllUsers() {
        List<User> users = service.getUsers();

        return  HttpResponse.builder()
                .statusCode(HttpCode.CREATED)
                .view("AllUsers")
                .model(users);
    }

    @HugoPost("/")
    public HttpResponse postNewUser(@HugoRequestParam("id") int id,
                                    @HugoRequestParam("name") String username,
                                    @HugoRequestParam("admin") boolean isAdmin) {

        var user = service.newUser(new User(id, username, isAdmin));
        return  HttpResponse.builder()
            .statusCode(HttpCode.CREATED)
                .view("userView")
                .model(user);
    }
}