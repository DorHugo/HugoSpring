import be.kdg.java.annotations.HugoController;
import be.kdg.java.http.HttpListener;
import be.kdg.java.http.MessageHandler;
import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfo;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

public class main {
    private static final Logger logger = Logger.getLogger(main.class.getName());

    public static void main(String[] args) {
        try (var scanResult =
                     new ClassGraph()
                             .enableAllInfo()
                             .acceptPackages("be.kdg.java")
                             .scan()) {
            var controllers = scanResult
                    .getClassesWithAnnotation(HugoController.class);

            Set<String> seen = new HashSet<>();

            controllers.stream()
                    .filter(controller -> {
                        String value = (String) controller
                                .getAnnotationInfo(HugoController.class)
                                .getParameterValues()
                                .getValue("value");

                        return !seen.add(value); // true == duplicate
                    })
                    .forEach(duplicate ->
                            logger.severe("Duplicate value found for @HugoController: " + duplicate.getName())
                    );

            for (ClassInfo annotation : scanResult.getAllAnnotations()) {
                logger.log(Level.INFO,"{0}",annotation.getName());
            }


            var listener = new HttpListener(8090, new MessageHandler());
            listener.start();


        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
