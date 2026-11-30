public class Main {

    public static void main(String[] args) {
        StorageManager s = new StorageManager();
        WeatherGetter w = new WeatherGetter();
        Config c = new Config();

        System.out.println("start");
        if (c.getTopic() == null || c.getTopic().equals("")) {
            s.log("please provide a topic");
        } else {
            String reminder = w.getMessage();
            Notifier n = new Notifier(reminder, c.getTopic());
            int num = n.pushNotification();
            if (num == -1) {
                s.log("rate limited, try using a hotspot");
            }

            s.log(reminder);
        }
        System.out.println("finished");

    }
    
}
