package be.kdg.java.hugoSpring.http.listener;

import be.kdg.java.hugoSpring.http.request.HttpRequestData;
import be.kdg.java.hugoSpring.http.request.HttpRequestReader;
import be.kdg.java.hugoSpring.http.response.HttpResponseWriter;
import be.kdg.java.hugoSpring.http.handler.MessageHandler;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

public class HttpListener {
    private static final Logger logger = Logger.getLogger(HttpListener.class.getName());

    private final int port;
    private final MessageHandler handler;
    private final HttpRequestReader requestReader;
    private final HttpResponseWriter responseWriter;

    public HttpListener(int port, MessageHandler handler) {
        this.port = port;
        this.handler = handler;
        this.requestReader = new HttpRequestReader();
        this.responseWriter = new HttpResponseWriter();
    }

    public void start() throws IOException {
        var isActive = true;
        logger.log(Level.INFO, "Starting HTTP server on port " + port);

        try (var serverSocket = new ServerSocket(port)) {
            while (isActive) {
                try (var socket = serverSocket.accept()) {
                    handleConnection(socket);
                }
            }
        }
    }

    private void handleConnection(Socket socket) {
        try (var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             var dos = new DataOutputStream(socket.getOutputStream())) {

            HttpRequestData request = requestReader.read(reader);
            String path = request.path();
            String body = request.body();

            String response = handler.handleMessage(path,body);

            responseWriter.write(dos, response);

            if (path.equals("/stop")) {
                logger.log(Level.INFO, "Shutdown signal received");
                System.exit(0);
            }

        } catch (IOException e) {
            logger.log(Level.WARNING, "Connection error: " + e.getMessage());
        }
    }
}
