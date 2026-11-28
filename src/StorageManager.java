import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.nio.file.Path;

import java.util.Properties;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.net.http.HttpRequest;
import java.net.URI;

// variables
// city name
// notification topic
// log folder

public class StorageManager {

    public StorageManager() {

    }

    // takes a message and puts it into a log file with a timestamp
    // the log file will be used to store reminder statements
    public void log(String message) {

        // returns the user's home directory so that a project folder can be built from it
        String parent = System.getProperty("user.home");

        // creates a project folder on user's local machine to store project files
        File projectFolder = new File(parent + "/.weather-reminder");
        projectFolder.mkdirs();

        // creates the log file
        File logFile = new File(projectFolder + "/weather.log");

        // try catch because FileWriter throws exception
        try (PrintWriter pw = new PrintWriter(new FileWriter(logFile, true))) {
            LocalDateTime now = LocalDateTime.now();
            pw.println(message + " at " + now.toString());

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void reminder() {

        
    }
}


// schedule
// automaticlly create config folder