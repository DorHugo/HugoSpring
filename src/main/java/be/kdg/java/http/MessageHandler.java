package be.kdg.java.http;

public class MessageHandler {
    public HttpResponse handleMessage(String httpMessage) {
        // TODO: dit is hard-coded... FIXEN
        return new HttpResponse("""
                HTTP/1.1 200
                Content-Type: text/plain
                
                Hello world
                """);
    }

}
