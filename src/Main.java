public class Main {

    public static void main(String[] args) {
        StorageManager s = new StorageManager();
        WeatherGetter w = new WeatherGetter();
        Config c = new Config();

        System.out.println("start");

        // the user must input their own topic name for notifications to work, so check for a null or empty topic
        if (c.getTopic() == null || c.getTopic().equals("")) {
            s.log("please provide a topic");
        } else {
            String reminder = w.getMessage();

            // if WeatherGetter is able to get data from wttr.in, create a notifier and push the notification.
            // ntfy is for weather reminders only, not errors. that job is for weather.log
            if (!reminder.equals("bad request")) {
                Notifier n = new Notifier(reminder, c.getTopic());
                int num = n.pushNotification();
                if (num == -1) {
                    s.log("rate limited, try using a hotspot");
                } else {
                    s.log(reminder);
                }
            } else {
                s.log(reminder);
            }
        }
        System.out.println("finished");

    }
    
}
