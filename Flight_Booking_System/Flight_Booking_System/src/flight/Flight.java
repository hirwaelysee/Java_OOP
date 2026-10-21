package flight;

import airport.Airport;

public class Flight {
    private String flightId;
    private String flightNumber;
    private Airport departureAirport;
    private Airport destinationAirport;
    private int availableSeats;

    public Flight(String flightId, String flightNumber, Airport departureAirport, Airport destinationAirport, int availableSeats) {
        this.flightId = flightId;
        this.flightNumber = flightNumber;
        this.departureAirport = departureAirport;
        this.destinationAirport = destinationAirport;
        this.availableSeats = availableSeats;
    }

    // setter and getter for flightid
    public String getFlightId() {
        return flightId;
    }
    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }

    // setter and getter for flightNumber
    public String getFlightNumber() {
        return flightNumber;
    }
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    // setter and getter for departure airport
    public Airport getDepartureAirport() {
        return departureAirport;
    }
    public void setDepartureAirport(Airport departureAirport) {
        this.departureAirport = departureAirport;
    }

    // setter and getter for arrival time
    public Airport getDestinationAirport() {
        return destinationAirport;
    }
    public void setDestinationAirport(Airport destinationAirport) {
        this.destinationAirport = destinationAirport;
    }

    // setter and getter for available seats
    public int getAvailableSeats() {
        return availableSeats;
    }
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    @Override
    public String toString() {
        return this.flightId + " " + this.flightNumber + " " + this.departureAirport + " " + this.destinationAirport;
    }
}
