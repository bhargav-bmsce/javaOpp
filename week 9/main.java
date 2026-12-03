
class BusReservation {

    private boolean seatAvailable = true;

    // Method without synchronization
    public void bookSeatWithoutSync(String customer) {
        if (seatAvailable) {
            System.out.println(customer + " is trying to book the seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            seatAvailable = false;
            System.out.println(customer + " successfully booked the seat!");
        } else {
            System.out.println(customer + " failed. Seat is already booked.");
        }
    }

    // Method with synchronization
    public synchronized void bookSeatWithSync(String customer) {
        if (seatAvailable) {
            System.out.println(customer + " is trying to book the seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            seatAvailable = false;
            System.out.println(customer + " successfully booked the seat!");
        } else {
            System.out.println(customer + " failed. Seat is already booked.");
        }
    }

    public void resetSeat() {
        seatAvailable = true;
    }
}

public class main {
    public static void main(String[] args) {
    
               System.out.print("Student Name: Bhargav \n");
                System.out.print("Student USN: 1BM26CS479-T \n");

        BusReservation bus = new BusReservation();

        System.out.println("=== WITHOUT SYNCHRONIZATION ===");

        Thread t1 = new Thread(() ->
            bus.bookSeatWithoutSync("Bhargav"));

        Thread t2 = new Thread(() ->
            bus.bookSeatWithoutSync("Chakravarthy"));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        bus.resetSeat();

        System.out.println("\n=== WITH SYNCHRONIZATION ===");

        Thread t3 = new Thread(() ->
            bus.bookSeatWithSync("Bhargav"));

        Thread t4 = new Thread(() ->
            bus.bookSeatWithSync("Chakravarthy"));

        t3.start();
        t4.start();

        try {
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
