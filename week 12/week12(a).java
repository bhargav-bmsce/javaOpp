
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {

        LinkedList<String> stops = new LinkedList<>();


        stops.addFirst("Majestic");
        stops.addLast("BMS College");
        stops.add(1, "Jayanagar");

        System.out.println("Bus Stops: " + stops);

        if (stops.contains("Jayanagar"))
            System.out.println("Stop found");
        else
            System.out.println("Stop not found");

        stops.remove("Jayanagar");
        System.out.println("After removal: " + stops);

        stops.remove(0);
        System.out.println("Final Route: " + stops);
    }
}
