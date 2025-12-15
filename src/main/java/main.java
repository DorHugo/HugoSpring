import be.kdg.java.http.HttpListener;
import be.kdg.java.http.MessageHandler;

import java.io.IOException;
import java.util.logging.Logger;

public class main {
    private static final Logger logger = Logger.getLogger(main.class.getName());

    public static void main(String[] args) throws IOException {
        MessageHandler handler = new MessageHandler();
        HttpListener listener = new HttpListener(8080, handler);
        listener.start();
    }
}
