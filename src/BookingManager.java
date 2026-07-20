import java.util.HashMap;

public class BookingManager {

    private HashMap<String, Booking> bookings;

    public BookingManager() {
        bookings = new HashMap<>();
    }

    // Add Booking
    public boolean addBooking(String customerName, String seatNumber) {

        if (bookings.containsKey(customerName)) {
            return false;
        }

        Booking booking = new Booking(customerName, seatNumber);
        bookings.put(customerName, booking);

        return true;
    }

    // Remove Booking
    public boolean removeBooking(String customerName) {

        if (!bookings.containsKey(customerName)) {
            return false;
        }

        bookings.remove(customerName);
        return true;
    }

    // Search Booking
    public Booking getBooking(String customerName) {
        return bookings.get(customerName);
    }

    // Display All Bookings
    public void displayBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No Bookings Available.");
            return;
        }

        System.out.println("\n------ Booking List ------");

        for (Booking booking : bookings.values()) {
            System.out.println(booking);
            System.out.println("--------------------------");
        }
    }

    // Check Customer Exists
    public boolean containsCustomer(String customerName) {
        return bookings.containsKey(customerName);
    }
}