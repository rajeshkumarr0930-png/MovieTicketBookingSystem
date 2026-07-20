import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Theater theater = new Theater(5, 5);
        BookingManager bookingManager = new BookingManager();

        int choice;

        do {

            System.out.println("\n========== Movie Ticket Booking System ==========");
            System.out.println("1. Display Seats");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. View All Bookings");
            System.out.println("5. Search Booking");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    theater.displaySeats();
                    break;

                case 2:

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    if (bookingManager.containsCustomer(name)) {
                        System.out.println("Customer already has a booking.");
                        break;
                    }

                    System.out.print("Enter Row (A-E): ");
                    char rowChar = Character.toUpperCase(sc.next().charAt(0));

                    System.out.print("Enter Column (1-5): ");
                    int col = sc.nextInt();

                    int row = rowChar - 'A';

                    if (theater.bookSeat(row, col - 1)) {

                        String seatNumber = "" + rowChar + col;

                        bookingManager.addBooking(name, seatNumber);

                        System.out.println("Ticket Booked Successfully.");

                    } else {

                        System.out.println("Seat Already Booked or Invalid Seat.");

                    }

                    break;

                case 3:

                    System.out.print("Enter Customer Name: ");
                    String cancelName = sc.nextLine();

                    Booking booking = bookingManager.getBooking(cancelName);

                    if (booking == null) {

                        System.out.println("Booking Not Found.");

                    } else {

                        String seat = booking.getSeatNumber();

                        int cancelRow = seat.charAt(0) - 'A';
                        int cancelCol = Integer.parseInt(seat.substring(1)) - 1;

                        theater.cancelSeat(cancelRow, cancelCol);

                        bookingManager.removeBooking(cancelName);

                        System.out.println("Booking Cancelled Successfully.");
                    }

                    break;

                case 4:

                    bookingManager.displayBookings();

                    break;

                case 5:

                    System.out.print("Enter Customer Name: ");
                    String search = sc.nextLine();

                    Booking result = bookingManager.getBooking(search);

                    if (result == null) {

                        System.out.println("Booking Not Found.");

                    } else {

                        System.out.println(result);

                    }

                    break;

                case 6:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice.");

            }

        } while (choice != 6);

        sc.close();
    }
}