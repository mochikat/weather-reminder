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
            // timeout so no delay
            .timeout(Duration.ofMinutes(1))
            .build();
        
        // empty string to store the reminder statement in
        String msg = "";
        try {
            HttpResponse<String> response = 
            client.send(request, BodyHandlers.ofString());
            
            // get data only if the request succeeded to avoid errors
            if (response.statusCode() == 200) {

                String data = response.body();

                // parsing the data, which gets the CURRENT weather condition
                // data format: Light rain|+38°F|0.00 in
                int start = data.indexOf("|");
                String condition = data.substring(0, start).toLowerCase();
                int temp = Integer.parseInt(data.substring(start + 2, start + 4));
                double rainAmount = Double.parseDouble(data.substring(start + 7, start + 11));

                msg += condition + ".";

                if (temp <= 60) {
                    msg += " Bring a jacket!";
                }

                // if rain more than 0.1 in or the string condition contains the word "rain" or "drizzle". 
                // if condition contains the keywords then obviously bring an umbrella
                // rain in mm suggests whether or not it has rained and is for sake of accuracy
                if (rainAmount >= 0.10 || condition.contains("rain") || condition.contains("drizzle")) {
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
}

