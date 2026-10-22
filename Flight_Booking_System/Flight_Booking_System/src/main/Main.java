package main;

import java.util.Scanner;
import airlineEmployee.AirlineEmployee;
import airport.Airport;
import booking.Booking;
import flight.Flight;
import passenger.Passenger;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // System storage arrays
        Airport[] airports = null;
        Flight[] flights = null;
        Passenger[] passengers = null;
        AirlineEmployee[] airlineEmployees = null;
        Booking[] bookings = null;

        int choice = 0;

        while (choice != 16) {
            System.out.println("1. Register Airport");
            System.out.println("2. Register Flight");
            System.out.println("3. Register Passenger");
            System.out.println("4. Register Airline Employee");
            System.out.println("5. Book a Flight");
            System.out.println("6. Cancel a Booking");
            System.out.println("7. View All Airports");
            System.out.println("8. View All Flights");
            System.out.println("9. View All Passengers");
            System.out.println("10. View All Airline Employees");
            System.out.println("11. View All Bookings");
            System.out.println("12. Search Flight by Flight Number");
            System.out.println("13. Search Passenger by Passport Number");
            System.out.println("14. Search Booking by Booking ID");
            System.out.println("15. Check Available Seats");
            System.out.println("16. Exit");

            System.out.println("Please enter your choice:");
            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: please enter a number between 1 and 16");
                continue;
            }

            switch (choice) {
                // Registering airports
                case 1:
                    System.out.println("Enter number of airports you want to register:");
                    int numberOfAirports = 0;
                    do {
                        try {
                            numberOfAirports = Integer.parseInt(input.nextLine());
                            if (numberOfAirports < 1) {
                                System.out.println("Please enter a number greater than 0");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a valid number");
                        }
                    } while (numberOfAirports < 1);

                    // Preserve previously registered airports
                    int previousAirportCount = (airports == null) ? 0 : airports.length;
                    Airport[] updatedAirports = new Airport[previousAirportCount + numberOfAirports];
                    for (int oldIdx = 0; oldIdx < previousAirportCount; oldIdx++) {
                        updatedAirports[oldIdx] = airports[oldIdx];
                    }
                    airports = updatedAirports;

                    for (int i = previousAirportCount; i < airports.length; i++) {
                        System.out.println("Enter details for airport " + (i + 1) + ":");

                        // Airport ID validation and uniqueness check across all records
                        int airportId = -1;
                        do {
                            try {
                                System.out.println("Enter airport ID:");
                                airportId = Integer.parseInt(input.nextLine());

                                if (airportId < 1) {
                                    System.out.println("Please note: airport ID cannot be less than 1");
                                    continue;
                                }

                                boolean isDuplicate = false;
                                for (int k = 0; k < i; k++) {
                                    if (airports[k] != null && airports[k].getAirportId() == airportId) {
                                        isDuplicate = true;
                                        break;
                                    }
                                }
                                if (isDuplicate) {
                                    System.out.println("Airport ID already in use. Please enter a different ID:");
                                    airportId = -1;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric ID");
                            }
                        } while (airportId < 1);

                        // Airport Name
                        String airportName = "";
                        do {
                            System.out.println("Enter airport name:");
                            airportName = input.nextLine().trim();
                            if (airportName.isEmpty()) {
                                System.out.println("Airport name cannot be empty. Please enter airport name:");
                            }
                        } while (airportName.isEmpty());

                        // Airport Code
                        String airportCode = "";
                        do {
                            System.out.println("Enter airport code (e.g. KGL):");
                            airportCode = input.nextLine().trim();
                            if (airportCode.isEmpty()) {
                                System.out.println("Airport code cannot be empty. Please enter airport code:");
                            }
                        } while (airportCode.isEmpty());

                        // Airport City
                        String airportCity = "";
                        do {
                            System.out.println("Enter airport city:");
                            airportCity = input.nextLine().trim();
                            if (airportCity.isEmpty()) {
                                System.out.println("Airport city cannot be empty. Please enter airport city:");
                            }
                        } while (airportCity.isEmpty());

                        // Airport Country
                        String airportCountry = "";
                        do {
                            System.out.println("Enter airport country:");
                            airportCountry = input.nextLine().trim();
                            if (airportCountry.isEmpty()) {
                                System.out.println("Airport country cannot be empty. Please enter airport country:");
                            }
                        } while (airportCountry.isEmpty());

                        Airport airport = new Airport(airportId, airportName, airportCode, airportCity, airportCountry);
                        airports[i] = airport;
                    }

                    // Displaying registered airports
                    System.out.println("\nRegistered Airports:");
                    for (int i = 0; i < airports.length; i++) {
                        System.out.println(airports[i].toString());
                    }
                    break;

                // Registering a flight
                case 2:
                    System.out.println("Enter number of flights you want to register:");
                    int numberOfFlights = 0;
                    do {
                        try {
                            numberOfFlights = Integer.parseInt(input.nextLine());
                            if (numberOfFlights < 1) {
                                System.out.println("Please enter a number greater than 0");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a valid number");
                        }
                    } while (numberOfFlights < 1);

                    // Preserve previously registered flights
                    int previousFlightCount = (flights == null) ? 0 : flights.length;
                    Flight[] updatedFlights = new Flight[previousFlightCount + numberOfFlights];
                    for (int oldIdx = 0; oldIdx < previousFlightCount; oldIdx++) {
                        updatedFlights[oldIdx] = flights[oldIdx];
                    }
                    flights = updatedFlights;

                    for (int i = previousFlightCount; i < flights.length; i++) {
                        System.out.println("Enter details for flight " + (i + 1) + ":");

                        // Flight ID validation and uniqueness check across all records
                        int flightId = 0;
                        do {
                            try {
                                System.out.println("Enter flight ID:");
                                flightId = Integer.parseInt(input.nextLine());
                                if (flightId < 1) {
                                    System.out.println("Flight ID cannot be less than 1");
                                    continue;
                                }

                                boolean isDuplicate = false;
                                for (int k = 0; k < i; k++) {
                                    if (flights[k] != null && flights[k].getFlightId() == flightId) {
                                        isDuplicate = true;
                                        break;
                                    }
                                }
                                if (isDuplicate) {
                                    System.out.println("Flight ID already in use. Please enter a different flight ID:");
                                    flightId = 0;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric ID");
                            }
                        } while (flightId < 1);

                        // Flight Number validation and uniqueness check across all records
                        String flightNumber = "";
                        do {
                            System.out.println("Enter flight number (e.g. WB101):");
                            flightNumber = input.nextLine().trim();
                            if (flightNumber.isEmpty()) {
                                System.out.println("Flight number cannot be empty. Please enter a flight number:");
                                continue;
                            }

                            boolean isDuplicate = false;
                            for (int k = 0; k < i; k++) {
                                if (flights[k] != null && flights[k].getFlightNumber().equalsIgnoreCase(flightNumber)) {
                                    isDuplicate = true;
                                    break;
                                }
                            }
                            if (isDuplicate) {
                                System.out.println("Flight number already in use. Please enter a unique flight number:");
                                flightNumber = "";
                            }
                        } while (flightNumber.isEmpty());

                        // Departure Airport Details
                        System.out.println("--- Departure Airport Details ---");
                        int departureId = -1;
                        do {
                            try {
                                System.out.println("Enter departure airport ID:");
                                departureId = Integer.parseInt(input.nextLine());
                                if (departureId < 1) {
                                    System.out.println("Departure airport ID cannot be less than 1");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric airport ID");
                            }
                        } while (departureId < 1);

                        String departureName = "";
                        do {
                            System.out.println("Enter departure airport name:");
                            departureName = input.nextLine().trim();
                            if (departureName.isEmpty()) {
                                System.out.println("Departure airport name cannot be empty. Please enter departure airport name:");
                            }
                        } while (departureName.isEmpty());

                        String departureCode = "";
                        do {
                            System.out.println("Enter departure airport code:");
                            departureCode = input.nextLine().trim();
                            if (departureCode.isEmpty()) {
                                System.out.println("Departure airport code cannot be empty. Please enter departure airport code:");
                            }
                        } while (departureCode.isEmpty());

                        String departureAirportCity = "";
                        do {
                            System.out.println("Enter departure airport city:");
                            departureAirportCity = input.nextLine().trim();
                            if (departureAirportCity.isEmpty()) {
                                System.out.println("Departure airport city cannot be empty. Please enter departure airport city:");
                            }
                        } while (departureAirportCity.isEmpty());

                        String departureAirportCountry = "";
                        do {
                            System.out.println("Enter departure airport country:");
                            departureAirportCountry = input.nextLine().trim();
                            if (departureAirportCountry.isEmpty()) {
                                System.out.println("Departure airport country cannot be empty. Please enter departure airport country:");
                            }
                        } while (departureAirportCountry.isEmpty());

                        // Destination Airport Details
                        System.out.println("--- Destination Airport Details ---");
                        int destinationAirportId = -1;
                        do {
                            try {
                                System.out.println("Enter destination airport ID:");
                                destinationAirportId = Integer.parseInt(input.nextLine());
                                if (destinationAirportId < 1) {
                                    System.out.println("Destination airport ID cannot be less than 1");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric airport ID");
                            }
                        } while (destinationAirportId < 1);

                        String destinationAirportName = "";
                        do {
                            System.out.println("Enter destination airport name:");
                            destinationAirportName = input.nextLine().trim();
                            if (destinationAirportName.isEmpty()) {
                                System.out.println("Destination airport name cannot be empty. Please enter destination airport name:");
                            }
                        } while (destinationAirportName.isEmpty());

                        String destinationAirportCode = "";
                        do {
                            System.out.println("Enter destination airport code:");
                            destinationAirportCode = input.nextLine().trim();
                            if (destinationAirportCode.isEmpty()) {
                                System.out.println("Destination airport code cannot be empty. Please enter destination airport code:");
                            }
                        } while (destinationAirportCode.isEmpty());

                        String destinationAirportCity = "";
                        do {
                            System.out.println("Enter destination airport city:");
                            destinationAirportCity = input.nextLine().trim();
                            if (destinationAirportCity.isEmpty()) {
                                System.out.println("Destination airport city cannot be empty. Please enter destination airport city:");
                            }
                        } while (destinationAirportCity.isEmpty());

                        String destinationAirportCountry = "";
                        do {
                            System.out.println("Enter destination airport country:");
                            destinationAirportCountry = input.nextLine().trim();
                            if (destinationAirportCountry.isEmpty()) {
                                System.out.println("Destination airport country cannot be empty. Please enter destination airport country:");
                            }
                        } while (destinationAirportCountry.isEmpty());

                        // Available Seats
                        int availableSeats = -1;
                        do {
                            try {
                                System.out.println("Enter number of available seats:");
                                availableSeats = Integer.parseInt(input.nextLine());
                                if (availableSeats < 1) {
                                    System.out.println("Available seats must be at least 1");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a valid seat count");
                            }
                        } while (availableSeats < 1);

                        Airport departureAirport = new Airport(departureId, departureName, departureCode, departureAirportCity, departureAirportCountry);
                        Airport destinationAirport = new Airport(destinationAirportId, destinationAirportName, destinationAirportCode, destinationAirportCity, destinationAirportCountry);

                        Flight obj = new Flight(flightId, flightNumber, departureAirport, destinationAirport, availableSeats);
                        flights[i] = obj;
                    }

                    System.out.println("\nRegistered Flights:");
                    for (Flight obj : flights) {
                        System.out.println(obj.toString());
                    }
                    break;

                // Registering a passenger
                case 3:
                    int passengerCount = 0;
                    do {
                        try {
                            System.out.println("How many passengers do you want to register?");
                            passengerCount = Integer.parseInt(input.nextLine());
                            if (passengerCount < 1) {
                                System.out.println("Please enter a number greater than 0");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a valid number");
                        }
                    } while (passengerCount < 1);

                    // Preserve previously registered passengers
                    int previousPassengerCount = (passengers == null) ? 0 : passengers.length;
                    Passenger[] updatedPassengers = new Passenger[previousPassengerCount + passengerCount];
                    for (int oldIdx = 0; oldIdx < previousPassengerCount; oldIdx++) {
                        updatedPassengers[oldIdx] = passengers[oldIdx];
                    }
                    passengers = updatedPassengers;

                    for (int i = previousPassengerCount; i < passengers.length; i++) {
                        System.out.println("Enter information for passenger " + (i + 1) + ":");

                        // Passenger ID validation and uniqueness check across all records
                        int passengerId = 0;
                        do {
                            try {
                                System.out.println("Enter passenger ID:");
                                passengerId = Integer.parseInt(input.nextLine());
                                if (passengerId < 1) {
                                    System.out.println("Passenger ID cannot be less than 1");
                                    continue;
                                }

                                boolean isDuplicate = false;
                                for (int k = 0; k < i; k++) {
                                    if (passengers[k] != null && passengers[k].getPassengerId() == passengerId) {
                                        isDuplicate = true;
                                        break;
                                    }
                                }
                                if (isDuplicate) {
                                    System.out.println("A passenger with this ID already exists. Enter a different ID:");
                                    passengerId = 0;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric ID");
                            }
                        } while (passengerId < 1);

                        // Passenger Name
                        String passengerName = "";
                        do {
                            System.out.println("Enter passenger name:");
                            passengerName = input.nextLine().trim();
                            if (passengerName.isEmpty()) {
                                System.out.println("Passenger name cannot be empty. Please enter passenger name:");
                            }
                        } while (passengerName.isEmpty());

                        // Passenger Email
                        String passengerEmail = "";
                        do {
                            System.out.println("Enter passenger email:");
                            passengerEmail = input.nextLine().trim();
                            if (passengerEmail.isEmpty()) {
                                System.out.println("Passenger email cannot be empty. Please enter passenger email:");
                            }
                        } while (passengerEmail.isEmpty());

                        // Passenger Age
                        int passengerAge = -1;
                        do {
                            try {
                                System.out.println("Enter passenger age:");
                                passengerAge = Integer.parseInt(input.nextLine());
                                if (passengerAge < 1) {
                                    System.out.println("Passenger age must be greater than 0");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a valid age");
                            }
                        } while (passengerAge < 1);

                        // Passenger Passport Number validation and uniqueness check across all records
                        String passportNumber = "";
                        do {
                            System.out.println("Enter passport number:");
                            passportNumber = input.nextLine().trim();
                            if (passportNumber.isEmpty()) {
                                System.out.println("Passport number cannot be empty. Please enter passport number:");
                                continue;
                            }

                            boolean isDuplicate = false;
                            for (int k = 0; k < i; k++) {
                                if (passengers[k] != null && passengers[k].getPassportNumber().equalsIgnoreCase(passportNumber)) {
                                    isDuplicate = true;
                                    break;
                                }
                            }
                            if (isDuplicate) {
                                System.out.println("A passenger with this passport number already exists. Enter a unique passport number:");
                                passportNumber = "";
                            }
                        } while (passportNumber.isEmpty());

                        Passenger passenger = new Passenger(passengerId, passengerName, passengerEmail, passengerAge, passportNumber);
                        passengers[i] = passenger;
                    }

                    System.out.println("\nRegistered Passengers:");
                    for (Passenger obj : passengers) {
                        System.out.println(obj.toString());
                    }
                    break;

                // Registering airline employee
                case 4:
                    int numberOfAirlineEmployees = 0;
                    do {
                        try {
                            System.out.println("Enter number of airline employees you want to register:");
                            numberOfAirlineEmployees = Integer.parseInt(input.nextLine());
                            if (numberOfAirlineEmployees < 1) {
                                System.out.println("Please enter a number greater than 0");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a valid number");
                        }
                    } while (numberOfAirlineEmployees < 1);

                    // Preserve previously registered airline employees
                    int previousEmployeeCount = (airlineEmployees == null) ? 0 : airlineEmployees.length;
                    AirlineEmployee[] updatedEmployees = new AirlineEmployee[previousEmployeeCount + numberOfAirlineEmployees];
                    for (int oldIdx = 0; oldIdx < previousEmployeeCount; oldIdx++) {
                        updatedEmployees[oldIdx] = airlineEmployees[oldIdx];
                    }
                    airlineEmployees = updatedEmployees;

                    for (int i = previousEmployeeCount; i < airlineEmployees.length; i++) {
                        System.out.println("Enter details for airline employee " + (i + 1) + ":");

                        // Employee ID validation and uniqueness check across all records
                        int employeeId = 0;
                        do {
                            try {
                                System.out.println("Enter airline employee ID:");
                                employeeId = Integer.parseInt(input.nextLine());
                                if (employeeId < 1) {
                                    System.out.println("Employee ID cannot be less than 1");
                                    continue;
                                }

                                boolean isDuplicate = false;
                                for (int k = 0; k < i; k++) {
                                    if (airlineEmployees[k] != null && airlineEmployees[k].getEmployeeId() == employeeId) {
                                        isDuplicate = true;
                                        break;
                                    }
                                }
                                if (isDuplicate) {
                                    System.out.println("An airline employee with this ID already exists. Enter a different ID:");
                                    employeeId = 0;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric ID");
                            }
                        } while (employeeId < 1);

                        // Employee Name
                        String employeeName = "";
                        do {
                            System.out.println("Enter airline employee name:");
                            employeeName = input.nextLine().trim();
                            if (employeeName.isEmpty()) {
                                System.out.println("Employee name cannot be empty. Please enter employee name:");
                            }
                        } while (employeeName.isEmpty());

                        // Employee Email
                        String employeeEmail = "";
                        do {
                            System.out.println("Enter airline employee email:");
                            employeeEmail = input.nextLine().trim();
                            if (employeeEmail.isEmpty()) {
                                System.out.println("Employee email cannot be empty. Please enter employee email:");
                            }
                        } while (employeeEmail.isEmpty());

                        // Employee Position
                        String employeePosition = "";
                        do {
                            System.out.println("Enter airline employee position:");
                            employeePosition = input.nextLine().trim();
                            if (employeePosition.isEmpty()) {
                                System.out.println("Employee position cannot be empty. Please enter employee position:");
                            }
                        } while (employeePosition.isEmpty());

                        // Stationed Airport Details
                        System.out.println("--- Stationed Airport Details ---");
                        int airportId = -1;
                        do {
                            try {
                                System.out.println("Enter airport ID for this employee:");
                                airportId = Integer.parseInt(input.nextLine());
                                if (airportId < 1) {
                                    System.out.println("Airport ID cannot be less than 1");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric ID");
                            }
                        } while (airportId < 1);

                        String airportName = "";
                        do {
                            System.out.println("Enter airport name:");
                            airportName = input.nextLine().trim();
                            if (airportName.isEmpty()) {
                                System.out.println("Airport name cannot be empty. Please enter airport name:");
                            }
                        } while (airportName.isEmpty());

                        String airportCode = "";
                        do {
                            System.out.println("Enter airport code:");
                            airportCode = input.nextLine().trim();
                            if (airportCode.isEmpty()) {
                                System.out.println("Airport code cannot be empty. Please enter airport code:");
                            }
                        } while (airportCode.isEmpty());

                        String airportCity = "";
                        do {
                            System.out.println("Enter airport city:");
                            airportCity = input.nextLine().trim();
                            if (airportCity.isEmpty()) {
                                System.out.println("Airport city cannot be empty. Please enter airport city:");
                            }
                        } while (airportCity.isEmpty());

                        String airportCountry = "";
                        do {
                            System.out.println("Enter airport country:");
                            airportCountry = input.nextLine().trim();
                            if (airportCountry.isEmpty()) {
                                System.out.println("Airport country cannot be empty. Please enter airport country:");
                            }
                        } while (airportCountry.isEmpty());

                        Airport airportStationed = new Airport(airportId, airportName, airportCode, airportCity, airportCountry);
                        AirlineEmployee airlineEmployee = new AirlineEmployee(employeeId, employeeName, employeeEmail, employeePosition, airportStationed);
                        airlineEmployees[i] = airlineEmployee;
                    }

                    System.out.println("\nRegistered Airline Employees:");
                    for (AirlineEmployee obj : airlineEmployees) {
                        System.out.println(obj.toString());
                    }
                    break;

                // Booking a flight
                case 5:
                    if (passengers == null || flights == null || airlineEmployees == null) {
                        System.out.println("Prerequisite missing: Passengers, Flights, and Airline Employees must all be registered before booking.");
                        break;
                    }

                    int numberOfBookings = 0;
                    do {
                        try {
                            System.out.println("Enter number of bookings you want to make:");
                            numberOfBookings = Integer.parseInt(input.nextLine());
                            if (numberOfBookings < 1) {
                                System.out.println("Please enter a number greater than 0");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a valid number");
                        }
                    } while (numberOfBookings < 1);

                    // Preserve previously registered bookings
                    int previousBookingCount = (bookings == null) ? 0 : bookings.length;
                    Booking[] updatedBookings = new Booking[previousBookingCount + numberOfBookings];
                    for (int oldIdx = 0; oldIdx < previousBookingCount; oldIdx++) {
                        updatedBookings[oldIdx] = bookings[oldIdx];
                    }
                    bookings = updatedBookings;

                    for (int i = previousBookingCount; i < bookings.length; i++) {
                        System.out.println("Enter details for booking " + (i + 1) + ":");

                        // Booking ID validation and uniqueness check across all records
                        int bookingId = 0;
                        do {
                            try {
                                System.out.println("Enter booking ID:");
                                bookingId = Integer.parseInt(input.nextLine());
                                if (bookingId < 1) {
                                    System.out.println("Booking ID cannot be less than 1");
                                    continue;
                                }

                                boolean isDuplicate = false;
                                for (int k = 0; k < i; k++) {
                                    if (bookings[k] != null && bookings[k].getBookingId() == bookingId) {
                                        isDuplicate = true;
                                        break;
                                    }
                                }
                                if (isDuplicate) {
                                    System.out.println("Booking ID already in use. Please enter a unique booking ID:");
                                    bookingId = 0;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric ID");
                            }
                        } while (bookingId < 1);

                        // Select passenger by passport number
                        Passenger selectedPassenger = null;
                        do {
                            System.out.println("Enter passenger passport number:");
                            String passNo = input.nextLine().trim();
                            for (int j = 0; j < passengers.length; j++) {
                                if (passengers[j] != null && passengers[j].getPassportNumber().trim().equalsIgnoreCase(passNo)) {
                                    selectedPassenger = passengers[j];
                                    break;
                                }
                            }
                            if (selectedPassenger == null) {
                                System.out.println("Passenger not found with passport: " + passNo + ". Please try again.");
                            }
                        } while (selectedPassenger == null);

                        // Select flight by flight number
                        Flight selectedFlight = null;
                        do {
                            System.out.println("Enter flight number:");
                            String flightNo = input.nextLine().trim();

                            for (int j = 0; j < flights.length; j++) {
                                if (flights[j] != null && flights[j].getFlightNumber().equalsIgnoreCase(flightNo)) {
                                    selectedFlight = flights[j];
                                    break;
                                }
                            }
                            if (selectedFlight == null) {
                                System.out.println("Flight not found with number: " + flightNo + ". Please try again.");
                            } else if (selectedFlight.getAvailableSeats() <= 0) {
                                System.out.println("No seats available on flight " + flightNo + ". Please select a different flight.");
                                selectedFlight = null;
                            }
                        } while (selectedFlight == null);

                        // Select airline employee by employee ID
                        AirlineEmployee selectedAirlineEmployee = null;
                        do {
                            try {
                                System.out.println("Enter airline employee ID processing this booking:");
                                int empId = Integer.parseInt(input.nextLine());
                                for (int j = 0; j < airlineEmployees.length; j++) {
                                    if (airlineEmployees[j] != null && airlineEmployees[j].getEmployeeId() == empId) {
                                        selectedAirlineEmployee = airlineEmployees[j];
                                        break;
                                    }
                                }
                                if (selectedAirlineEmployee == null) {
                                    System.out.println("Airline employee not found with ID: " + empId + ". Please try again.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric employee ID");
                            }
                        } while (selectedAirlineEmployee == null);

                        // Deduct seat and confirm booking
                        selectedFlight.setAvailableSeats(selectedFlight.getAvailableSeats() - 1);
                        Booking newBooking = new Booking(bookingId, selectedPassenger, selectedFlight, selectedAirlineEmployee, "CONFIRMED");

                        bookings[i] = newBooking;
                        System.out.println("Flight booked successfully! Remaining seats on flight: " + selectedFlight.getAvailableSeats());
                    }
                    break;

                // Cancel a booking
                case 6:
                    if (bookings == null) {
                        System.out.println("No bookings have been made yet!");
                        break;
                    }

                    int cancelId = 0;
                    do {
                        try {
                            System.out.println("Enter booking ID to cancel:");
                            cancelId = Integer.parseInt(input.nextLine());
                            if (cancelId < 1) {
                                System.out.println("Booking ID cannot be less than 1");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: booking ID must be a number");
                        }
                    } while (cancelId < 1);

                    boolean foundBooking = false;
                    for (int i = 0; i < bookings.length; i++) {
                        if (bookings[i] != null && bookings[i].getBookingId() == cancelId) {
                            foundBooking = true;
                            if (bookings[i].getBookingStatus().equalsIgnoreCase("CANCELLED")) {
                                System.out.println("This booking is already cancelled.");
                            } else {
                                bookings[i].setBookingStatus("CANCELLED");
                                bookings[i].getFlight().setAvailableSeats(bookings[i].getFlight().getAvailableSeats() + 1);
                                System.out.println("Booking ID " + cancelId + " cancelled successfully. Seat restored to flight!");
                            }
                            break;
                        }
                    }
                    if (!foundBooking) {
                        System.out.println("No booking found with ID: " + cancelId);
                    }
                    break;

                // View all airports
                case 7:
                    if (airports == null) {
                        System.out.println("No airports have been registered yet!");
                    } else {
                        System.out.println("--- All Registered Airports ---");
                        for (int i = 0; i < airports.length; i++) {
                            if (airports[i] != null) {
                                System.out.println(airports[i].toString());
                            }
                        }
                    }
                    break;

                // View all flights
                case 8:
                    if (flights == null) {
                        System.out.println("No flights have been registered yet!");
                    } else {
                        System.out.println("--- All Registered Flights ---");
                        for (int i = 0; i < flights.length; i++) {
                            if (flights[i] != null) {
                                System.out.println(flights[i].toString());
                            }
                        }
                    }
                    break;

                // View all passengers
                case 9:
                    if (passengers == null) {
                        System.out.println("No passengers have been registered yet!");
                    } else {
                        System.out.println("--- All Registered Passengers ---");
                        for (int i = 0; i < passengers.length; i++) {
                            if (passengers[i] != null) {
                                System.out.println(passengers[i].toString());
                            }
                        }
                    }
                    break;

                // View all airline employees
                case 10:
                    if (airlineEmployees == null) {
                        System.out.println("No airline employees have been registered yet!");
                    } else {
                        System.out.println("--- All Registered Airline Employees ---");
                        for (int i = 0; i < airlineEmployees.length; i++) {
                            if (airlineEmployees[i] != null) {
                                System.out.println(airlineEmployees[i].toString());
                            }
                        }
                    }
                    break;

                // View all bookings
                case 11:
                    if (bookings == null) {
                        System.out.println("No bookings have been registered yet!");
                    } else {
                        System.out.println("--- All Bookings ---");
                        for (int i = 0; i < bookings.length; i++) {
                            if (bookings[i] != null) {
                                System.out.println(bookings[i].toString() + " | Status: " + bookings[i].getBookingStatus());
                            }
                        }
                    }
                    break;

                // Search flight by flight number
                case 12:
                    if (flights == null) {
                        System.out.println("No flights have been registered yet!");
                        break;
                    }

                    String searchFlightNumber = "";
                    do {
                        System.out.println("Enter the flight number you want to look for:");
                        searchFlightNumber = input.nextLine().trim();
                        if (searchFlightNumber.isEmpty()) {
                            System.out.println("Flight number cannot be empty. Please enter flight number:");
                        }
                    } while (searchFlightNumber.isEmpty());

                    boolean flightFound = false;
                    for (int i = 0; i < flights.length; i++) {
                        if (flights[i] != null && flights[i].getFlightNumber().equalsIgnoreCase(searchFlightNumber)) {
                            System.out.println("Flight Found: " + flights[i].toString());
                            flightFound = true;
                            break;
                        }
                    }
                    if (!flightFound) {
                        System.out.println("No flight found with flight number: " + searchFlightNumber);
                    }
                    break;

                // Search passenger by passport number
                case 13:
                    if (passengers == null) {
                        System.out.println("No passengers have been registered yet!");
                        break;
                    }

                    String searchPassportNumber = "";
                    do {
                        System.out.println("Enter the passport number you want to look for:");
                        searchPassportNumber = input.nextLine().trim();
                        if (searchPassportNumber.isEmpty()) {
                            System.out.println("Passport number cannot be empty. Please enter passport number:");
                        }
                    } while (searchPassportNumber.isEmpty());

                    boolean passengerFound = false;
                    for (int i = 0; i < passengers.length; i++) {
                        if (passengers[i] != null && passengers[i].getPassportNumber().equalsIgnoreCase(searchPassportNumber)) {
                            System.out.println("Passenger Found: " + passengers[i].toString());
                            passengerFound = true;
                            break;
                        }
                    }
                    if (!passengerFound) {
                        System.out.println("No passenger found with passport number: " + searchPassportNumber);
                    }
                    break;

                // Search booking by booking ID
                case 14:
                    if (bookings == null) {
                        System.out.println("No bookings have been registered yet!");
                        break;
                    }

                    int searchBookingId = -1;
                    do {
                        try {
                            System.out.println("Enter the booking ID you want to look for:");
                            searchBookingId = Integer.parseInt(input.nextLine());
                            if (searchBookingId < 1) {
                                System.out.println("Booking ID cannot be less than 1");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: booking ID must be a number");
                        }
                    } while (searchBookingId < 1);

                    boolean bookingFound = false;
                    for (int i = 0; i < bookings.length; i++) {
                        if (bookings[i] != null && bookings[i].getBookingId() == searchBookingId) {
                            System.out.println("Booking Found: " + bookings[i].toString() + " | Status: " + bookings[i].getBookingStatus());
                            bookingFound = true;
                            break;
                        }
                    }
                    if (!bookingFound) {
                        System.out.println("No booking found with ID: " + searchBookingId);
                    }
                    break;

                // Check available seats by flight number
                case 15:
                    if (flights == null) {
                        System.out.println("No flights have been registered yet!");
                        break;
                    }

                    String checkFlightNumber = "";
                    do {
                        System.out.println("Enter the flight number to check available seats:");
                        checkFlightNumber = input.nextLine().trim();
                        if (checkFlightNumber.isEmpty()) {
                            System.out.println("Flight number cannot be empty. Please enter flight number:");
                        }
                    } while (checkFlightNumber.isEmpty());

                    boolean seatFlightFound = false;
                    for (int i = 0; i < flights.length; i++) {
                        if (flights[i] != null && flights[i].getFlightNumber().equalsIgnoreCase(checkFlightNumber)) {
                            System.out.println("Flight " + flights[i].getFlightNumber() + " has " + flights[i].getAvailableSeats() + " available seats.");
                            seatFlightFound = true;
                            break;
                        }
                    }
                    if (!seatFlightFound) {
                        System.out.println("No flight found with flight number: " + checkFlightNumber);
                    }
                    break;

                // Exit
                case 16:
                    System.out.println("Thank you for visiting our system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice: please select an option between 1 and 16");
                    break;
            }
        }
        input.close();
    }
}