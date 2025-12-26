package be.kdg.java.hugoSpring.routing;

import be.kdg.java.hugoSpring.annotations.HugoController;
import be.kdg.java.hugoSpring.annotations.HugoGet;
import be.kdg.java.hugoSpring.annotations.HugoPost;
import io.github.classgraph.ClassGraph;

import java.lang.reflect.Method;
import java.util.*;
import java.util.logging.Logger;

public class Routes {
    private static final Logger logger = Logger.getLogger(Routes.class.getName());

    private final List<RouteEntry> routes = new ArrayList<>();

    public Routes() {
        this.setupRoutes();
    }

    private void setupRoutes() {
        Set<String> seenPaths = new HashSet<>();

        try (var scanResult = new ClassGraph()
                .enableAllInfo()
                .scan()) {

            var controllers = scanResult
                    .getClassesWithAnnotation(HugoController.class.getName());

            // Controleer dat base paths uniek zijn
            for (var classInfo : controllers) {
                Class<?> clazz = classInfo.loadClass();

                String basePath = clazz.getAnnotation(HugoController.class).value();
                if (basePath == null)
                    throw new IllegalStateException("Controller annotation can't be null " + clazz.getName());

                if (seenPaths.contains(basePath))
                    throw new IllegalStateException("Duplicate controller route found: " + basePath + " in class " + clazz.getName());

                seenPaths.add(basePath);
            }
            seenPaths.clear();

            // Voeg GET en POST routes toe
            for (var classInfo : controllers) {
                setupGetRoutes(classInfo.loadClass());
                setupPostRoutes(classInfo.loadClass());
            }
        }
    }

    private void setupGetRoutes(Class<?> clazz) {
        Set<String> seenFullPaths = new HashSet<>();
        String basePath = normalizePath(clazz.getAnnotation(HugoController.class).value());

        List<Method> methods = Arrays.stream(clazz.getDeclaredMethods())
                .filter(m -> m.isAnnotationPresent(HugoGet.class))
                .toList();

        for (var method : methods) {
            HugoGet annotation = method.getAnnotation(HugoGet.class);
            String fullPath = basePath + normalizePath(annotation.value());

            if (seenFullPaths.contains(fullPath))
                throw new IllegalStateException("Duplicate route found: " + fullPath + " in class " + clazz.getName());

            var route = new RouteEntry(clazz, method, fullPath);
            routes.add(route);
            logger.info("Added GET route: " + route);
            seenFullPaths.add(fullPath);
        }
    }

    private void setupPostRoutes(Class<?> clazz) {
        Set<String> seenFullPaths = new HashSet<>();
        String basePath = normalizePath(clazz.getAnnotation(HugoController.class).value());

        List<Method> methods = Arrays.stream(clazz.getDeclaredMethods())
                .filter(m -> m.isAnnotationPresent(HugoPost.class))
                .toList();

        for (var method : methods) {
            HugoPost annotation = method.getAnnotation(HugoPost.class);
            String fullPath = basePath + normalizePath(annotation.value());

            if (seenFullPaths.contains(fullPath))
                throw new IllegalStateException("Duplicate route found: " + fullPath + " in class " + clazz.getName());

            var route = new RouteEntry(clazz, method, fullPath);
            routes.add(route);
            logger.info("Added POST route: " + route);
            seenFullPaths.add(fullPath);
        }
    }

    private String normalizePath(String path) {
        if (path == null || path.isBlank()) return "/";
        return path.startsWith("/") ? path : "/" + path;
    }

    public List<RouteEntry> getRoutes() {
        return Collections.unmodifiableList(routes);
    }


    public RouteEntryMatch findRouteEntryFromPath(String path) {
        for (RouteEntry route : routes) {
            if (route.getPathVariables().isEmpty() && route.getFullPath().equals(path)) {
                return new RouteEntryMatch(route, Map.of());
            }
        }

        for (RouteEntry route : routes) {
            Map<String, String> params = route.match(path);
            if (params != null) {
                return new RouteEntryMatch(route, params);
            }
        }
        return null;
    }
}
