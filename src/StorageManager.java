import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.time.LocalDateTime;

public class StorageManager {

    public StorageManager() {

    }

    // takes a message and puts it into a log file with a timestamp
    // the log file will be used to store reminder statements
    public void log(String message) {

        // returns the user's home directory so that a project folder can be built from it
        String parent = System.getProperty("user.home");

        // creates a hidden folder on user's local machine to store files containing user dependent information
        File projectFolder = new File(parent + "/.weather-reminder");
        projectFolder.mkdirs();

        // creates the log file
        File logFile = new File(projectFolder + "/weather.log");
        try (PrintWriter pw = new PrintWriter(new FileWriter(logFile, true))) {
            LocalDateTime now = LocalDateTime.now();
            pw.println(message + " at " + now.toString());

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}