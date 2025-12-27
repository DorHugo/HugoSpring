package be.kdg.java.hugoSpring;

import be.kdg.java.hugoSpring.annotations.HugoSpringApplication;
import be.kdg.java.hugoSpring.http.listener.HttpListener;

import java.io.IOException;

public class HugoSpring {
    public static void run(Class<?> primarySource, String[] args) throws IOException {
        if (!primarySource.isAnnotationPresent(HugoSpringApplication.class)) {
            throw new RuntimeException("Error: class missing @HugoSpringApplication");
        }

        var ann = primarySource.getAnnotation(HugoSpringApplication.class);
        int port = ann.port();

        HttpListener httpListener = new HttpListener(port);
        httpListener.start();
    }
}
