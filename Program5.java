import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private static final int TOTAL_SEATS = 10;
    private boolean[] seats = new boolean[TOTAL_SEATS + 1]; // seats 1..10

    void reserve(int seatNo) throws SeatAlreadyBookedException {
        if (seatNo < 1 || seatNo > TOTAL_SEATS)
            throw new IllegalArgumentException("Invalid seat number: " + seatNo + " (valid: 1-" + TOTAL_SEATS + ")");
        if (seats[seatNo])
            throw new SeatAlreadyBookedException("Seat " + seatNo + " is already booked!");
        seats[seatNo] = true;
        System.out.println("Seat " + seatNo + " booked successfully.");
    }
}

public class Program5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();
        char more = 'y';
        while (more == 'y' || more == 'Y') {
            try {
                System.out.print("Enter seat number to reserve: ");
                int seat = Integer.parseInt(sc.nextLine().trim());
                r.reserve(seat);
            } catch (NumberFormatException e) {
                System.out.println("Incorrect input: please enter a number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Transaction completed.");
            }
            System.out.print("Book another seat? (y/n): ");
            String line = sc.nextLine().trim();
            more = line.isEmpty() ? 'n' : line.charAt(0);
        }
    }
}
