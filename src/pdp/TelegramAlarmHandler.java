package pdp;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
import java.util.logging.LogRecord;
import java.util.logging.StreamHandler;

public class TelegramAlarmHandler extends StreamHandler {
    public TelegramAlarmHandler() {
        setFilter(new TelegramAlarmFilter());
        setFormatter(new TelegramAlarmFormatter());
    }
    @Override
    public synchronized void publish(LogRecord record) {
        if(isLoggable(record)){
            String json= """
                    {
                    "chat_id": "%s",
                    "text": "%s"
                    """.formatted(Secrets.CHAT_ID,getFormatter().format(record));
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .uri(URI.create(Secrets.SEND_MESSAGE))
                    .header("Content-Type", "application/json")
                    .build();
            try{
                client.send(request, HttpResponse.BodyHandlers.ofString());
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            Scanner sc = new Scanner(System.in);
            String s = sc.nextLine();
            System.out.println(s);
            System.out.println(getFormatter().format(record).formatted(s)+"<------");

        }
    }

    @Override
    public boolean isLoggable(LogRecord record) {
        return getFilter().isLoggable(record);
    }
}
