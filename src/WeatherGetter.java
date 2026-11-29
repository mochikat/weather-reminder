import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;

public class WeatherGetter {
    
    public WeatherGetter() {

    }

    public String getMessage() {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://wttr.in?format=%25C%7C%25f%7C%25p"))
            .timeout(Duration.ofMinutes(1))
            .build();
        
        String msg = "";
        try {
            HttpResponse<String> response = 
            client.send(request, BodyHandlers.ofString());
            
            if (response.statusCode() == 200) {

                String data = response.body();

                int start = data.indexOf("|");

                String condition = data.substring(0, start).toLowerCase();
                int temp = Integer.parseInt(data.substring(start + 2, start + 4));
                double rain = Double.parseDouble(data.substring(start + 7, start + 11));

                msg += "Currently " + condition + ".";

                if (temp <= 60) {
                    msg += " Bring a jacket!";
                }

                if (rain >= 5.00 || condition.contains("rain")) {
                    msg += " Bring an umbrella!"; 
                }

            } else {
                return "bad request";
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return msg.trim();
    }

    public void pushNotification() {

    }
}

