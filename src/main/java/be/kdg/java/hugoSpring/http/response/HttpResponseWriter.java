package be.kdg.java.hugoSpring.http.response;

import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;


public class HttpResponseWriter {
    public void write(DataOutputStream output, String response) throws IOException {
        output.write(response.getBytes(StandardCharsets.UTF_8));
        output.flush();
    }
}

