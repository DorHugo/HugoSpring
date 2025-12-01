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
                        while (reader.ready()) {
                            sb.append(reader.readLine()).append('\n');
                        }

                        System.out.println(sb);

                        try (var dos = new DataOutputStream(socket.getOutputStream())) {
                            dos.write(this.handler.handleMessage(sb.toString())
                                    .body()
                                    .getBytes(StandardCharsets.UTF_8));
                        }

                        // TODO: deze code hoort thuis is een message handler
                        var path = sb.toString().split("\n")[0].split(" ")[1];
                        if (path.equals("/stop")) {
                            isActive = false;
                        }
                    }
                }
            }
        }
    }

}
