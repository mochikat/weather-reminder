import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

public class WeatherGetter {
    
    public WeatherGetter() {

    }

    public String getMessage() {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://wttr.in?format=%25f%7C%25p"))
            .build();
        System.out.println("started");
        String msg = "";
        try {
            HttpResponse<String> response = 
            client.send(request, BodyHandlers.ofString());
            
            if (response.statusCode() == 200) {

                String data = response.body();
                int temp = Integer.parseInt(data.substring(1, 3));
                double rain = Double.parseDouble(data.substring(7, 11));

                if (temp <= 60) {
                    msg += "Bring a jacket! ";
                }

                if (rain >= 5.00) {
                    msg += "Bring an umbrella! "; 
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
}

