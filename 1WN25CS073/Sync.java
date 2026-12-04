class BusReservation {
    boolean seat = false;
    void bookSeat(String name) {
        if (!seat) {
            System.out.println(name + " is trying to book the seat");
            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e);
            }
            seat = true;
            System.out.println(name + " booked the seat");
        } else {
            System.out.println(name + " could not book the seat");
        }
    }
    synchronized void bookSeatSync(String name) {
        if (!seat) {
            System.out.println(name + " is trying to book the seat");
            seat = true;
            System.out.println(name + " booked the seat");
        } else {
            System.out.println(name + " could not book the seat");
        }
    }
}
class Customer extends Thread {
    BusReservation bus;
    Customer(BusReservation bus, String name) {
        super(name);
        this.bus = bus;
    }
    public void run() {
        bus.bookSeat(getName());
    }
}
public class Sync{
    public static void main(String[] args) throws Exception {
        BusReservation bus = new BusReservation();
        System.out.println("Without Synchronization:");
        Customer t1 = new Customer(bus, "Lisha");
        Customer t2 = new Customer(bus, "Disha");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        bus.seat = false;
        System.out.println("\nWith Synchronization:");
        Thread t3 = new Thread(() -> bus.bookSeatSync("Lisha"));
        Thread t4 = new Thread(() -> bus.bookSeatSync("Disha"));
        t3.start();
        t4.start();
        t3.join();
        t4.join();
    }
}