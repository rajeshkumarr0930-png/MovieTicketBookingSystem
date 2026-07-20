public class Booking {

    // Instance Variables
    private String customerName;
    private String seatNumber;

    // Constructor
    public Booking(String customerName, String seatNumber) {
        this.customerName = customerName;
        this.seatNumber = seatNumber;
    }

    // Getter for Customer Name
    public String getCustomerName() {
        return customerName;
    }

    // Getter for Seat Number
    public String getSeatNumber() {
        return seatNumber;
    }

    // Setter for Customer Name
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    // Setter for Seat Number
    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    // Display Booking Details
    @Override
    public String toString() {
        return "Customer Name : " + customerName +
               "\nSeat Number   : " + seatNumber;
    }
}