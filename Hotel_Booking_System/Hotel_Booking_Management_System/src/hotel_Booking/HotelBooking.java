package hotel_Booking;

public class HotelBooking {

    private int bookingId;
    private String customerName;
    private String roomType;
    private int numberOfNights;
    private int numberOfGuests;
    private double roomPrice;
    private double discount;
    private double totalAmount;

    public HotelBooking(
            int bookingId,
            String customerName,
            String roomType,
            int numberOfNights,
            int numberOfGuests
    )
    {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomType = roomType;
        this.numberOfNights = numberOfNights;
        this.numberOfGuests = numberOfGuests;
    }

    //getters for bookingId
    public int getBookingId() {
        return bookingId;
    }
    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    //getter for customer name
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    // getter for room type
    public String getRoomType() {
        return roomType;
    }
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    // getter for number of nights
    public int getNumberOfNights() {
        return numberOfNights;
    }
    public void setNumberOfNights(int numberOfNights) {
        this.numberOfNights = numberOfNights;
    }

    // getter for number of guests
    public int getNumberOfGuests() {
        return numberOfGuests;
    }
    public void setNumberOfGuests(int numberOfGuests) {
        this.numberOfGuests = numberOfGuests;
    }

    // getter and setter for room price
    public double getRoomPrice() {
        return roomPrice;
    }

    public void setRoomPrice(double roomPrice) {
        this.roomPrice = roomPrice;
    }

    // getter and setter for discount
    public double getDiscount() {
        return discount;
    }
    public void setDiscount(double discount) {
        this.discount = discount;
    }

    // getter and setter for total amount
    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }


    // method to output details for a booking
    public void bookingDetails(){
        System.out.println("========================================");
        System.out.println("Booking ID: " + this.bookingId);
        System.out.println("Customer Name: " + this.customerName);
        System.out.println("Room Type: " + this.roomType);
        System.out.println("Number of Nights: " + this.numberOfNights);
        System.out.println("Number of Guests: " + this.numberOfGuests);
        System.out.println("Room Price: $" + this.roomPrice);
        System.out.println("Discount: " + this.discount);
        System.out.println("Total Amount: $" + this.totalAmount);
        System.out.println("======================================");
    }

    // you could also use the toString method and override it.
//    @Override
//    public String toString() {
//        return "Booking Id: " + this.bookingId + " Customer Name: " + this.customerName + " Room Type: " +this.roomType + " Number of nights: " +this.numberOfNights + " Number of guests: " +this.numberOfGuests;
//    }

}
