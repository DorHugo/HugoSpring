package be.kdg.java.api;


import be.kdg.java.hugoSpring.annotations.HugoController;
import be.kdg.java.hugoSpring.annotations.HugoGet;
import be.kdg.java.hugoSpring.annotations.HugoPathParam;
import be.kdg.java.hugoSpring.annotations.HugoQuery;
import be.kdg.java.hugoSpring.http.response.HttpResponse;
import be.kdg.java.hugoSpring.http.enums.HttpCode;

@HugoController("/api/hugos")
public class ApiController {
    public ApiController() {
    }

    @HugoGet("/LetsGo/{name}/{admin}")
    public HttpResponse GetHgo(@HugoPathParam("name") String name,
                               @HugoPathParam("admin") boolean admin,
                               @HugoQuery("id") int id) {
        User user = new User(id,name, admin);

        return HttpResponse.builder()
                .statusCode(HttpCode.OK)
                .view("testmodel")
                .model(user);
    }
}
