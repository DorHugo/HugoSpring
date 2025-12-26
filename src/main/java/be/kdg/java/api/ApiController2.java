package be.kdg.java.api;


import be.kdg.java.hugoSpring.annotations.HugoController;
import be.kdg.java.hugoSpring.annotations.HugoGet;
import be.kdg.java.hugoSpring.annotations.HugoPost;

@HugoController("/api/hugo")
public class ApiController2 {
    public ApiController2() {
    }

    @HugoGet("/Get")
    public void GetHgo(){
        System.out.println("get");
    }

    @HugoPost("/Get")
    public void PostHugo(){
        System.out.println("post");
    }
}