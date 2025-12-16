package be.kdg.java.http;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.nio.charset.StandardCharsets;

public class HttpListener {
    private final int port;
    private final MessageHandler handler;

    public HttpListener(int port, MessageHandler handler) {
        this.port = port;
        this.handler = handler;
    }

    public void start() throws IOException {
        var isActive = true;

        try (var serverSocket = new ServerSocket(this.port)) {
            while (isActive) {
                try (var socket = serverSocket.accept()) {
                    var sb = new StringBuilder();

                    try (var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                        String line;

                        while ((line = reader.readLine()) != null && !line.isEmpty()) {
                            sb.append(line).append('\n');
                        }

                        if (sb.isEmpty()) {
                            continue;
                        }

                        var requestLine = sb.toString().split("\n")[0];
                        var parts = requestLine.split(" ");

                        // Valideer dat we genoeg parts hebben
                        if (parts.length < 2) {
                            System.err.println("Invalid HTTP request: " + requestLine);
                            continue;
                        }

                        var path = parts[1];

                        try (var dos = new DataOutputStream(socket.getOutputStream())) {
                            dos.write(this.handler.handleMessage(path)
                                    .getBytes(StandardCharsets.UTF_8));
                        }

                        if (path.equals("/stop")) {
                            isActive = false;
                        }
                    }
                }
            }
        }
    }
}
