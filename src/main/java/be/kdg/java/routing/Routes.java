package be.kdg.java.routing;

import be.kdg.java.annotations.HugoController;
import be.kdg.java.annotations.HugoGet;
import be.kdg.java.annotations.HugoPost;
import be.kdg.java.http.enums.HttpCode;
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

            //Check if all controllers have unique value's
            for (var classInfo : controllers) {
                Class<?> clazz = classInfo.loadClass();

                String basePath = clazz.getAnnotation(HugoController.class).value();

                if (basePath == null)
                    throw new IllegalStateException("Controller annotation cant be null " + clazz.getName());

                if (seenPaths.contains(basePath))
                    throw new IllegalStateException("Duplicate controller route found: " + basePath + " in class " + clazz.getName());

                seenPaths.add(basePath);
            }
            seenPaths.clear();

            //Add Routes with right Post/Get Methods
            for (var classInfo : controllers) {
                setupGetRoutes(classInfo.loadClass());
                setupPostRoutes(classInfo.loadClass());
            }
        }
    }

    private void setupGetRoutes(Class<?> clazz) {
        Set<String> seenFullPaths = new HashSet<>();
        String basePath = clazz.getAnnotation(HugoController.class).value();

        List<Method> methods = Arrays.stream(clazz.getDeclaredMethods())
                .filter(method -> method.isAnnotationPresent(HugoGet.class))
                .toList();

        for (var method : methods) {

            HugoGet annotation = method.getAnnotation(HugoGet.class);
            String methodPath = annotation.value();
            String fullPath = basePath + methodPath;


            if (seenFullPaths.contains(fullPath))
                throw new IllegalStateException("Duplicate controller route found: " + fullPath + " in class " + clazz.getName());

            var route = new RouteEntry(clazz,method,fullPath,null);
            routes.add(route);
            logger.info("Added Get route: " + route);

            seenFullPaths.add(basePath);
        }

    }
    private void setupPostRoutes(Class<?> clazz) {
        Set<String> seenFullPaths = new HashSet<>();
        String basePath = clazz.getAnnotation(HugoController.class).value();

        List<Method> methods = Arrays.stream(clazz.getDeclaredMethods())
                .filter(method -> method.isAnnotationPresent(HugoPost.class))
                .toList();

        for (var method : methods) {
            HugoPost annotation = method.getAnnotation(HugoPost.class);
            String methodPath = annotation.value();
            String fullPath = basePath + methodPath;


            if (seenFullPaths.contains(fullPath))
                throw new IllegalStateException("Duplicate Mehtod route found: " + fullPath + " in class " + clazz.getName());

            var route = new RouteEntry(clazz,method,fullPath,null);
            routes.add(route);
            logger.info("Added Post route: " + route.getFullPath());

            seenFullPaths.add(basePath);
        }


    }













    public List<RouteEntry> getRoutes() {
        return Collections.unmodifiableList(routes);
    }

















    public HttpCode findAndExecute(String path) {
        for (RouteEntry route : routes) {
            if (route.getFullPath().equals(path)) {
                executeControllerMethod(route);
                return HttpCode.ACCEPTED;
            }
        }
        return HttpCode.NOT_FOUND;
    }

    private void executeControllerMethod(RouteEntry route) {
        try {
            Object controller = route.getControllerInstance();
            if (controller instanceof Class<?>) {
                controller = ((Class<?>) controller).getDeclaredConstructor().newInstance();
            }
            route.getMethod().setAccessible(true);
            route.getMethod().invoke(controller);

        } catch (Exception e) {
            logger.severe("Error executing controller method: " + e.getMessage());
            e.printStackTrace();
        }
    }
}