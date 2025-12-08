import be.kdg.java.annotations.HugoController;
import be.kdg.java.http.HttpListener;
import be.kdg.java.http.MessageHandler;
import be.kdg.java.routing.Routes;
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
       Routes routes = new Routes();
       logger.log(Level.INFO,"Al Routes: {0}",routes.getRoutes());
    }
}
