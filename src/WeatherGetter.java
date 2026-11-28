import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

import com.google.gson.Gson;

public class WeatherGetter {
    
    public WeatherGetter() {
        

    }

    public void getAvgTemp() {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://wttr.in?format=j1"))
            .build();
        System.out.println("started");
        try {
            HttpResponse<String> response = 
            client.send(request, BodyHandlers.ofString());
            
            if (response.statusCode() == 200) {
                System.out.println("success");
            } else {
                System.out.println("bad request");
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
