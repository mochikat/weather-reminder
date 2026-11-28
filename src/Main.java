public class Main {

    public static void main(String[] args) {
        System.out.println("start");
        StorageManager s = new StorageManager();
        WeatherGetter w = new WeatherGetter();
        s.log(w.getMessage());
        System.out.println("finished");
    }
    
}
