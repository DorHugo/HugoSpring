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

    public HttpListener(int port) {
        this.port = port;
        this.handler = new MessageHandler();
        this.requestReader = new HttpRequestReader();
        this.responseWriter = new HttpResponseWriter();
    }

    public void start() throws IOException {
        var isActive = true;
        logger.log(Level.INFO, "Starting HTTP server on port " + port);

        // Open a server socket to listen for incoming connections
        try (var serverSocket = new ServerSocket(port)) {
            while (isActive) {
                // Accept incoming request and handle the connection
                try (var socket = serverSocket.accept()) {
                    handleConnection(socket);
                }
            }
        }
    }

    private void handleConnection(Socket socket) {
        // Read the Http reques
        try (var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             var dos = new DataOutputStream(socket.getOutputStream())) {

            // Parse everything in their own parts, body, header,path,protocol and method("GET","POST",...)
            HttpRequestData request = requestReader.read(reader);

            // Handle the request and generate a response
            String response = handler.handleMessage(
                    request.path(),
                    request.body(),
                    request.headers()
            );

            // Write the response back to the client
            responseWriter.write(dos, response);

        } catch (IOException e) {
            logger.log(Level.WARNING, "Connection error: " + e.getMessage());
        }
    }
}
