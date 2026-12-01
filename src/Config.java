import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Properties;

public class Config {

    private Properties prop = new Properties();
    
    public Config() {

        //creates file config.properties
        String parent = System.getProperty("user.home");
        File projectFolder = new File(parent + "/.weather-reminder");
        projectFolder.mkdirs();

        // config.properties contains the user's topic so it must be in the hidden file .weather-reminder
        File configFile = new File(projectFolder + "/config.properties");
        
        if (!configFile.exists()) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(configFile))) {
                pw.println("topic=YOUR_TOPIC");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // read contents into a Properties object
        try (BufferedReader br = new BufferedReader(new FileReader(configFile))) {
            prop.load(br);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    // gets the topic value every time it is called; no need to create a new BufferedReader every time 
    public String getTopic() {
        String topic = prop.getProperty("topic");

        if (topic == null || topic.equals("YOUR_TOPIC")) {
            return null;
        } else {
            return topic.trim();
        }

    }
}
