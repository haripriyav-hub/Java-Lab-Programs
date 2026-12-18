class BusReservation {
    private int availableSeats = 1;

    // Unsynchronized: race condition possible
    void bookUnsafe(String customer) {
        if (availableSeats > 0) {
            try { Thread.sleep(50); } catch (InterruptedException e) { }
            availableSeats--;
            System.out.println(customer + " booked the seat. Seats left: " + availableSeats);
        } else {
            System.out.println(customer + " could not book (no seats).");
        }
    }

    // Synchronized: safe access
    synchronized void bookSafe(String customer) {
        if (availableSeats > 0) {
            try { Thread.sleep(50); } catch (InterruptedException e) { }
            availableSeats--;
            System.out.println(customer + " booked the seat. Seats left: " + availableSeats);
        } else {
            System.out.println(customer + " could not book (no seats).");
        }
    }

    void reset() {
        availableSeats = 1;
    }
}

class Customer extends Thread {
    private BusReservation bus;
    private boolean safe;

    Customer(String name, BusReservation bus, boolean safe) {
        super(name);
        this.bus = bus;
        this.safe = safe;
    }

    public void run() {
        if (safe) bus.bookSafe(getName());
        else bus.bookUnsafe(getName());
    }
}

public class Program9 {
    static void runDemo(BusReservation bus, boolean safe) throws InterruptedException {
        bus.reset();
        Customer c1 = new Customer("Customer-1", bus, safe);
        Customer c2 = new Customer("Customer-2", bus, safe);
        c1.start();
        c2.start();
        c1.join();
        c2.join();
    }

    public static void main(String[] args) throws InterruptedException {
        BusReservation bus = new BusReservation();

        System.out.println("=== Without synchronization (race condition) ===");
        runDemo(bus, false);

        System.out.println("\n=== With synchronization ===");
        runDemo(bus, true);
    }
}
