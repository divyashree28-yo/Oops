import java.util.Scanner;
import java.util.InputMismatchException;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}
class Reservation {
    boolean seats[] = new boolean[6];
    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {
        if (seatNo < 1 || seatNo > 5) {
            throw new IllegalArgumentException("Invalid seat number!");
        }

        if (seats[seatNo]) {
            throw new SeatAlreadyBookedException("Seat already booked!");
        }
        seats[seatNo] = true;
        System.out.println("Seat " + seatNo + " booked successfully.");
    }
}
public class Excep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();
        try {
            System.out.print("Enter seat number (1-5): ");
            int n = sc.nextInt();
            r.reserveSeat(n);
        }
        catch (InputMismatchException e) {
            System.out.println("Incorrect input! Enter a number.");
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Transaction completed.");
        }

        sc.close();
    }
}
