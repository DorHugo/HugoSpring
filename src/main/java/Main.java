import be.kdg.java.hugoSpring.http.listener.HttpListener;
import be.kdg.java.hugoSpring.http.handler.MessageHandler;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) throws IOException {
        MessageHandler handler = new MessageHandler();
        HttpListener listener = new HttpListener(8080, handler);
        logger.log(Level.INFO, "Starting HTTP server");
        listener.start();
    }
}
