package be.kdg.java.hugoSpring;

import be.kdg.java.hugoSpring.annotations.HugoSpringApplication;
import be.kdg.java.hugoSpring.http.listener.HttpListener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class HugoSpring {
    private static final Logger log = LoggerFactory.getLogger(HugoSpring.class);

    public static void run(Class<?> primarySource, String[] args) throws IOException {
        if (primarySource == null) {
            log.error("primarySource must not be null");
            throw new IllegalArgumentException("primarySource must not be null");
        }

        log.debug("Starting HugoSpring.run for class {}", primarySource.getName());

        if (!primarySource.isAnnotationPresent(HugoSpringApplication.class)) {
            log.error("Class {} is missing @HugoSpringApplication annotation", primarySource.getName());
            throw new RuntimeException("Error: class missing @HugoSpringApplication");
        }

        var ann = primarySource.getAnnotation(HugoSpringApplication.class);
        int port = ann.port();

        HttpListener httpListener = new HttpListener(port);
        httpListener.start();
    }
}
