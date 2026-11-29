public class Main {

    public static void main(String[] args) {
        StorageManager s = new StorageManager();
        WeatherGetter w = new WeatherGetter();
        Config c = new Config();

        System.out.println("start");
        System.out.println(c.getTopic());
        Notifier n = new Notifier(w.getMessage(), c.getTopic());

        System.out.println(n.pushNotification());
        System.out.println("finished");

    }
    
}
