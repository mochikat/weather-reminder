import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.Properties;
import java.time.Duration;

public class Notifier {

    private String notification;
    private String topic;

    public Notifier(String notification, String topic) {
        this.notification = notification;
        this.topic = topic;
    }

    public boolean pushNotification() {
        
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://ntfy.sh/" + topic))
            .POST(HttpRequest.BodyPublishers.ofString(notification))
            .timeout(Duration.ofMinutes(1))
            .build();
        try {
            HttpResponse<String> response = 
            client.send(request, BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return true;
            } else {
                System.out.println("failed");
                System.out.println(response.statusCode());
                return false;
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return false;
    }
}
