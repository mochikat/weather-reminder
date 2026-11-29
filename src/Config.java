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

        String parent = System.getProperty("user.home");
        File projectFolder = new File(parent + "/.weather-reminder");
        projectFolder.mkdirs();

        File configFile = new File(projectFolder + "/config.properties");
        if (!configFile.exists()) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(configFile))) {
            
                pw.println("topic=YOUR_TOPIC");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        try (BufferedReader br = new BufferedReader(new FileReader(configFile))) {
            prop.load(br);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public String getTopic() {
        String topic = prop.getProperty("topic");

        if (topic == null || topic.equals("YOUR_TOPIC")) {
            return "please provide a topic";
        } else {
            return topic.trim();
        }

    }
}
