package booking;

import airlineEmployee.AirlineEmployee;
import passenger.Passenger;
import flight.Flight;

public class Booking {
    private int bookingId;
    private Passenger passenger;
    private Flight flight;
    private AirlineEmployee employee;
    private String bookingStatus;

    private Booking(int bookingId, Passenger passenger, Flight flight, AirlineEmployee employee, String bookingStatus) {
        this.bookingId = bookingId;
        this.passenger = passenger;
        this.flight = flight;
        this.employee = employee;
        this.bookingStatus = bookingStatus;
    }

    public int getBookingId() {
        return bookingId;
    }
    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public Passenger getPassenger() {
        return passenger;
    }
    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }
    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public AirlineEmployee getEmployee() {
        return employee;
    }
    public void setEmployee(AirlineEmployee employee) {
        this.employee = employee;
    }
    public String getBookingStatus() {
        return bookingStatus;
    }
    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    @Override
    public String toString() {
        return this.bookingId + " " +  this.passenger + " " + this.flight + " " + this.employee;
    }

}
