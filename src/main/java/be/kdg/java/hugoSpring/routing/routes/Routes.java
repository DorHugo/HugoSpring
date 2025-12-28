package be.kdg.java.hugoSpring.routing.routes;

import be.kdg.java.hugoSpring.annotations.HugoController;
import be.kdg.java.hugoSpring.annotations.HugoGet;
import be.kdg.java.hugoSpring.annotations.HugoPost;
import io.github.classgraph.ClassGraph;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;
import java.util.*;

public class Routes {
    private static final Logger logger = LoggerFactory.getLogger(Routes.class);

    private final List<RouteEntry> routes = new ArrayList<>();
    private final Map<Class<?>, Object> singletonInstances = new HashMap<>();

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

            // control basepath are unique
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

            // Create singleton instances for all controllers
            for (var classInfo : controllers) {
                Class<?> clazz = classInfo.loadClass();
                try {
                    Object instance = clazz.getDeclaredConstructor().newInstance();
                    singletonInstances.put(clazz, instance);
                    logger.info("Created singleton instance for controller: {}",clazz.getName());
                } catch (Exception e) {
                    throw new IllegalStateException("Failed to instantiate controller: " + clazz.getName(), e);
                }
            }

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
            String fullGetPath = basePath + normalizePath(annotation.value());

            if (seenFullPaths.contains(fullGetPath))
                throw new IllegalStateException("Duplicate route found: " + fullGetPath + " in class " + clazz.getName());

            Object controllerInstance = singletonInstances.get(clazz);
            var route = new RouteEntry(controllerInstance, method, fullGetPath,"GET");
            routes.add(route);
            logger.info("Added GET route: {}", route);
            seenFullPaths.add(fullGetPath);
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
            String fullPostPath = basePath + normalizePath(annotation.value());

            if (seenFullPaths.contains(fullPostPath))
                throw new IllegalStateException("Duplicate route found: " + fullPostPath + " in class " + clazz.getName());

            Object controllerInstance = singletonInstances.get(clazz);
            var route = new RouteEntry(controllerInstance, method, fullPostPath,"POST");
            routes.add(route);
            logger.info("Added POST route: {}", route);
            seenFullPaths.add(fullPostPath);
        }
    }

    private String normalizePath(String path) {
        if (path == null || path.isBlank()) return "/";
        return path.startsWith("/") ? path : "/" + path;
    }

    public RouteEntryMatch findRouteEntryFromPath(String path, String httpMethod) {
        //First get all routes matching the HTTP method
        List<RouteEntry> methodMatchingRoutes = routes.stream()
                .filter(r -> r.getHttpMethod().equalsIgnoreCase(httpMethod))
                .toList();

        //Check for exacte match (without path variables)
        for (RouteEntry route : methodMatchingRoutes) {
            if (route.getPathVariables().isEmpty() && route.getFullPath().equals(path)) {
                logger.info("Found {} route for path: {}", httpMethod, path);
                return new RouteEntryMatch(route, Map.of());
            }
        }

        //Check for match with path variables
        for (RouteEntry route : methodMatchingRoutes) {
            Map<String, String> params = route.match(path);
            if (params != null) {
                logger.info("Found {} route with variables for path: {}", httpMethod, path);
                return new RouteEntryMatch(route, params);
            }
        }

        logger.warn("No route found for {} {}", httpMethod, path);
        return null;
    }
}
