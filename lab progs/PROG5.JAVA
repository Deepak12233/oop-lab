import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean[] seats = new boolean[10];

    void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        if (seatNumber < 1 || seatNumber > 10) {
            throw new ArrayIndexOutOfBoundsException("Invalid seat number! Please choose between 1 and 10.");
        }
        if (seats[seatNumber - 1]) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked.");
        }
        seats[seatNumber - 1] = true;
        System.out.println("Seat " + seatNumber + " reserved successfully.");
    }
}

public class RailwayReservationDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation res = new Reservation();
        char choice;

        do {
            try {
                System.out.print("\nEnter seat number to book (1-10): ");
                int seat = sc.nextInt();
                res.reserveSeat(seat);
            } catch (InputMismatchException e) {
                System.out.println("Error: Incorrect user input. Please enter a numeric seat number.");
                sc.nextLine();
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Booking Failed: " + e.getMessage());
            } finally {
                System.out.println("Transaction attempt completed.");
            }

            System.out.print("Do you want to book another seat? (y/n): ");
            choice = sc.next().charAt(0);
        } while (choice == 'y' || choice == 'Y');

        sc.close();
    }
}
