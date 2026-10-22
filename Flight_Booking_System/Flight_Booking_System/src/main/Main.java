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

        // arrays for the storage
        Airport[] airports = null;
        Flight[] flights = null;
        Passenger[] passengers = null;
        AirlineEmployee[] airlineEmployees = null;
        Booking[] bookings = null;

        int choice= 0;

        while(choice != 16){
            System.out.println("1. Register Airport");
            System.out.println("2. Register Flight");
            System.out.println("3. Register Passenger");
            System.out.println("4. Register Airline Employeee");
            System.out.println("5. Book a Flight");
            System.out.println("6. Cancel a Booking");
            System.out.println("7. View All Airports");
            System.out.println("8. View All Flights");
            System.out.println("9. View All Passengers");
            System.out.println("10. View All Airline Employees");
            System.out.println("11. View All Bookings");
            System.out.println("12. Search Flight by Flight Number");
            System.out.println("13. Search Passenger by Passport Number");
            System.out.println("14. Search Booking by Passport Number");
            System.out.println("15. Check Available Seats");
            System.out.println("16. Exit");

            System.out.println("Please enter your choice");
            choice = Integer.parseInt(input.nextLine());

            switch(choice){
                // registering airports
                case 1:
                    System.out.println("Enter number of airports you want to register");

                    int numberOfAirports = Integer.parseInt(input.nextLine());

                    airports = new Airport[numberOfAirports];

                    for(int i = 0; i < numberOfAirports; i++){
                        //airport id
                        System.out.println("Enter details for the "+ (i+1) + " aiport");
                        int airportId = -1;
                        do{
                            try{
                                System.out.println("Enter airport ID");
                                airportId = Integer.parseInt(input.nextLine());

                                if(airportId < 1){
                                    System.out.println("Please airport id can't be less than 0");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Invalid input: please input a number");
                            }

                        }while(airportId<1);
                        // airport name
                        String airportName = "";
                        do{
                            System.out.println("Enter airport name");
                            airportName = input.nextLine();
                            if(airportName.isEmpty()){
                                System.out.println("Please enter airport name");
                            }
                        }while(airportName.isEmpty());

                        // airport code
                        String airportCode = "";
                        do{
                            System.out.println("Enter airport Code");
                            airportCode = input.nextLine();
                            if(airportCode.isEmpty()){
                                System.out.println("Please enter airport name");
                            }
                        }while(airportCode.isEmpty());

                        // airport city
                        String airportCity = "";
                        do{
                            System.out.println("Enter airport city");
                            airportCity = input.nextLine();
                            if(airportCity.isEmpty()){
                                System.out.println("Please enter airport city");
                            }
                        }while(airportCity.isEmpty());

                        // airport country
                        String airportCountry = "";
                        do{
                            System.out.println("Enter airport country");
                            airportCountry = input.nextLine();
                            if(airportCountry.isEmpty()){
                                System.out.println("Please enter airport country");
                            }
                        }while(airportCountry.isEmpty());

                        Airport airport = new Airport(airportId, airportName, airportCode, airportCity, airportCountry);
                        airports[i] = airport;
                    }
                    // displaying airport details
                    for(int i = 0; i < airports.length; i++){
                        System.out.println(airports[i].toString());
                    }
                break;


                // registering a flight
                case 2:
                    System.out.println("Enter number of Flights you want to register");
                    int numberOfFlights;

                    numberOfFlights = Integer.parseInt(input.nextLine());
                    flights = new Flight[numberOfFlights];

                    for(int i = 0; i < numberOfFlights; i++){
                        // flight id
                        System.out.println("Enter details for "+ (i+1) + " flight");
                        int flightId = 0;
                        do{
                            try{
                                System.out.println("Enter flight's ID");
                                flightId = Integer.parseInt(input.nextLine());
                                if(flightId <1){
                                    System.out.println("Please enter flight ID");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Invalid input: please input a number");
                            }

                        }while(flightId<1);

                        // flight Number
                        String flightNumber = "";
                        do{
                            System.out.println("Enter flight's number");
                            flightNumber = input.nextLine();
                            if(flightNumber.isEmpty()){
                                System.out.println("Please enter a flight number");
                            }
                        }while(flightNumber.isEmpty());

                        // departure Airport details
                        int departureId = -1;
                        do{
                            try{
                                System.out.println("Enter airport ID");
                                departureId = Integer.parseInt(input.nextLine());

                                if(departureId < 1){
                                    System.out.println("Please airport id can't be less than 0");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Invalid input: please input a number");
                            }

                        }while(departureId<1);

                        // airport name
                        String departureName = "";
                        do{
                            System.out.println("Enter departure airport name");
                            departureName = input.nextLine();
                            if(departureName.isEmpty()){
                                System.out.println("Please enter departure airport name");
                            }
                        }while(departureName.isEmpty());

                        // airport code
                        String departureCode = "";
                        do{
                            System.out.println("Enter departure airport Code");
                            departureCode = input.nextLine();
                            if(departureCode.isEmpty()){
                                System.out.println("Please enter departure airport name");
                            }
                        }while(departureCode.isEmpty());

                        // airport city
                        String departureAirportCity = "";
                        do{
                            System.out.println("Enter departure airport city");
                            departureAirportCity = input.nextLine();
                            if(departureAirportCity.isEmpty()){
                                System.out.println("Please enter departure airport city");
                            }
                        }while(departureAirportCity.isEmpty());

                        // airport country
                        String departureAirportCountry = "";
                        do{
                            System.out.println("Enter departure airport country");
                            departureAirportCountry = input.nextLine();
                            if(departureAirportCountry.isEmpty()){
                                System.out.println("Please enter departure airport country");
                            }
                        }while(departureAirportCountry.isEmpty());

                        // destination airport

                        // flight id
                        int destinationFlightId = -1;
                        do{
                            System.out.println("Enter destination flight's ID");
                            destinationFlightId = Integer.parseInt(input.nextLine());
                            if(destinationFlightId < 1){
                                System.out.println("Please enter destination flight ID above 0");
                            }
                        }while(destinationFlightId < 1);

                        // flight Number
                        String destinationFlightNumber = "";
                        do{
                            System.out.println("Enter destination flight's number");
                            destinationFlightNumber = input.nextLine();
                            if(destinationFlightNumber.isEmpty()){
                                System.out.println("Please enter a destination flight number");
                            }
                        }while(destinationFlightNumber.isEmpty());

                        // departure Airport details
                        int destinationAirportId = -1;
                        do{
                            try{
                                System.out.println("Enter destination airport ID");
                                destinationAirportId = Integer.parseInt(input.nextLine());

                                if(destinationAirportId < 1){
                                    System.out.println("Please destination airport id can't be less than 0");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Invalid input: please input a number");
                            }

                        }while(destinationAirportId<1);
                        // airport name
                        String destinationAirportName = "";
                        do{
                            System.out.println("Enter destination airport name");
                            destinationAirportName = input.nextLine();
                            if(destinationAirportName.isEmpty()){
                                System.out.println("Please enter destination airport name");
                            }
                        }while(destinationAirportName.isEmpty());

                        // airport code
                        String destinationAirportCode = "";
                        do{
                            System.out.println("Enter destination airport Code");
                            destinationAirportCode = input.nextLine();
                            if(destinationAirportCode.isEmpty()){
                                System.out.println("Please enter destination airport name");
                            }
                        }while(destinationAirportCode.isEmpty());

                        // airport city
                        String destinationAirportCity = "";
                        do{
                            System.out.println("Enter destination airport city");
                            destinationAirportCity = input.nextLine();
                            if(destinationAirportCity.isEmpty()){
                                System.out.println("Please enter destination airport city");
                            }
                        }while(destinationAirportCity.isEmpty());

                        // airport country
                        String destinationAirportCountry = "";
                        do{
                            System.out.println("Enter destination airport country");
                            destinationAirportCountry = input.nextLine();
                            if(destinationAirportCountry.isEmpty()){
                                System.out.println("Please enter destination airport country");
                            }
                        }while(destinationAirportCountry.isEmpty());

                        // available seats
                        int availableSeats = -1;

                        do{
                            try{
                                System.out.println("Enter number of seats");
                                availableSeats = Integer.parseInt(input.nextLine());
                                if(availableSeats < 1){
                                    System.out.println("Please enter number of seats they shouldn't be less than 1");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Invalid input: please input a number");
                            }
                        }while(availableSeats < 1);

                        // creation of flight object
                        Airport departureAirport = new Airport(departureId, departureName, departureCode, departureAirportCity, departureAirportCountry);
                        Airport destinationAirport = new Airport(destinationFlightId, destinationAirportName, destinationAirportCode, destinationAirportCity, destinationAirportCountry);

                        Flight obj = new Flight(flightId, flightNumber, departureAirport, destinationAirport, availableSeats);
                        flights[i] = obj;
                    }
                    for(Flight obj : flights){
                        System.out.println(obj.toString());
                    }
                break;

                // registering a passenger
                case 3:
                    int passengerCount = 0;
                    // passengers you want to register
                    do{
                        try{
                            System.out.println("How many Passengers you want to register");
                            passengerCount =  Integer.parseInt(input.nextLine());
                            if(passengerCount < 1){
                                System.out.println("Please enter the number of Passengers you want to register");
                            }
                        }catch(NumberFormatException e){
                            System.out.println("Invalid input: please input a number");
                        }
                    }while(passengerCount < 1);

                    passengers = new Passenger[passengerCount];

                    for(int i = 0; i < passengerCount; i++){
                        System.out.println("Enter information of passenger "+ (i+1));
                        // passenger id
                        int passengerId = 0;
                        do{
                            try{
                                System.out.println("Enter the passenger id");
                                passengerId = Integer.parseInt(input.nextLine());
                                if(passengerId < 1){
                                    System.out.println("Please enter the passenger id");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Invalid input: please input a number");
                            }

                        }while(passengerId < 1);

                        // passengerName
                        String passengerName = "";
                        do{
                            System.out.println("Enter passenger name");
                            passengerName = input.nextLine();
                            if(passengerName.isEmpty()){
                                System.out.println("Please enter the passenger name");
                            }
                        }while(passengerName.isEmpty());

                        // passenger email
                        String passengerEmail = "";
                        do{
                            System.out.println("Enter passenger email");
                            passengerEmail = input.nextLine();
                            if(passengerEmail.isEmpty()){
                                System.out.println("Please enter the passenger email");
                            }
                        }while(passengerEmail.isEmpty());

                        // passenger age
                        int passengerAge = -1;
                        do{
                            try{
                                System.out.println("Enter passenger age");
                                passengerAge = Integer.parseInt(input.nextLine());
                                if(passengerAge < 1){
                                    System.out.println("Please enter the passenger age");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Invalid input: please input a number");
                            }
                        }while(passengerAge < 1);

                        // passenger passport number
                        String passportNumber = "";
                        do{
                            System.out.println("Enter passport number");
                            passportNumber = input.nextLine();
                            if(passportNumber.isEmpty()){
                                System.out.println("Please enter a passport number");
                            }
                        }while(passportNumber.isEmpty());
                        Passenger passenger = new Passenger(passengerId, passengerName, passengerEmail, passengerAge, passportNumber);
                        passengers[i] = passenger;
                    }
                    // displaying the information of the passenger
                    for(Passenger obj : passengers){
                        System.out.println(obj.toString());
                    }
                break;


                // Registering airline employee
                case 4:
                    int numberOfAirlineEmployees= 0;
                    // validation of number of airline employees
                    do{
                        try{
                            System.out.println("Enter number of airline employee you want to register");
                            numberOfAirlineEmployees = Integer.parseInt(input.nextLine());
                            if(numberOfAirlineEmployees < 1){
                                System.out.println("Please enter the number of airline employee you want to register");
                            }
                        }catch (NumberFormatException e){
                            System.out.println("Invalid input: please input a number");
                        }
                    }while(numberOfAirlineEmployees < 1);

                    for(int i = 0; i < numberOfAirlineEmployees; i++){
                        System.out.println("Enter airline employee "+(i+1));
                        // airline employee id
                        int employeeId = 0;
                        do{
                            try{
                                System.out.println("Enter airline employee id");
                                employeeId = Integer.parseInt(input.nextLine());
                                if(employeeId < 1){
                                    System.out.println("Please enter the airline employee id");
                                }
                            }catch (NumberFormatException e){
                                System.out.println("Invalid input: please input a number");
                            }
                        }while(employeeId < 1);

                        // employee name
                        String employeeName = "";
                        do{
                            System.out.println("Enter airline employee name");
                            employeeName = input.nextLine();
                            if(employeeName.isEmpty()){
                                System.out.println("Please enter the airline employee name");
                            }
                        }while(employeeName.isEmpty());

                        // employee name
                        String employeeEmail = "";
                        do{
                            System.out.println("Enter airline employee email");
                            employeeEmail = input.nextLine();
                            if(employeeEmail.isEmpty()){
                                System.out.println("Please enter the airline employee email");
                            }
                        }while(employeeEmail.isEmpty());

                        // employee position
                        String employeePosition = "";
                        do{
                            System.out.println("Enter airline employee position");
                            employeePosition = input.nextLine();
                            if(employeePosition.isEmpty()){
                                System.out.println("Please enter the airline employee position");
                            }
                        }while(employeePosition.isEmpty());

                        // airport details
                        int airportId = -1;
                        do{
                            try{
                                System.out.println("Enter airport ID for the airline employee you want to register");
                                airportId = Integer.parseInt(input.nextLine());

                                if(airportId < 1){
                                    System.out.println("Please airport id can't be less than 0");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Invalid input: please input a number");
                            }

                        }while(airportId<1);
                        // airport name
                        String airportName = "";
                        do{
                            System.out.println("Enter airport name for the employee you want to register");
                            airportName = input.nextLine();
                            if(airportName.isEmpty()){
                                System.out.println("Please enter airport name");
                            }
                        }while(airportName.isEmpty());

                        // airport code
                        String airportCode = "";
                        do{
                            System.out.println("Enter airport Code for the employee you want to register");
                            airportCode = input.nextLine();
                            if(airportCode.isEmpty()){
                                System.out.println("Please enter airport name");
                            }
                        }while(airportCode.isEmpty());

                        // airport city
                        String airportCity = "";
                        do{
                            System.out.println("Enter airport city for the employee you want to register");
                            airportCity = input.nextLine();
                            if(airportCity.isEmpty()){
                                System.out.println("Please enter airport city");
                            }
                        }while(airportCity.isEmpty());

                        // airport country
                        String airportCountry = "";
                        do{
                            System.out.println("Enter airport country for the employee you want to register");
                            airportCountry = input.nextLine();
                            if(airportCountry.isEmpty()){
                                System.out.println("Please enter airport country");
                            }
                        }while(airportCountry.isEmpty());

                        Airport obj = new Airport(airportId, airportName, airportCode, airportCity, airportCountry);
                        AirlineEmployee airlineEmployee = new AirlineEmployee(employeeId, employeeName, employeeEmail, employeePosition,obj);

                        airlineEmployees[i] = airlineEmployee;
                    }
                    // outputting employee information
                    for(AirlineEmployee obj : airlineEmployees){
                        System.out.println(obj.toString());;
                    }
                break;

                // booking a flight
                case 5:
                    // to select a booking you need to be a passenger and
                    // flights should be registered and airline employees should
                    // have employees
                    if(passengers == null || flights == null || airlineEmployees == null){
                        System.out.println("Please make sure passengers, flights, and employees are registered");
                        break;
                    }

                    // registering number of bookings and it's validation
                    int numberOfBookings = 0;
                    do{
                        try{
                            System.out.println("Enter number of bookings");
                            numberOfBookings = Integer.parseInt(input.nextLine());
                            if(numberOfBookings < 1){
                                System.out.println("Please enter the number of bookings");
                            }
                        }catch(IllegalArgumentException e){}
                    }while(numberOfBookings < 1);

                    bookings = new Booking[numberOfBookings];

                    for(int i = 0; i < numberOfBookings; i++){
                        System.out.println("Enter details for booking "+(i+1));

                        // booking id for the booking and it's validation
                        int bookingId = 0;
                        do{
                            try{
                                System.out.println("Enter booking id for booking ");
                                bookingId = Integer.parseInt(input.nextLine());
                                if(bookingId < 1){
                                    System.out.println("Please enter the booking id");
                                }
                            }catch (IllegalArgumentException e){
                                System.out.println("Invalid input please try again");
                            }
                        }while(bookingId < 1);

                        // select passenger by passport
                        Passenger selectedPassenger = null;
                        // continue retrying until you enter a valid passenger
                        do{
                            try{
                                System.out.println("Enter passenger passport number");
                                String passNo = input.nextLine().trim();
                                for(int j = 0; j < passengers.length; j++){
                                    if(passengers[j].getPassportNumber().trim().equalsIgnoreCase(passNo)){
                                        selectedPassenger = passengers[j];
                                        break;
                                    }
                                }
                                if(selectedPassenger == null){
                                    System.out.println("Passenger not found with passport: "+passNo);
                                }
                            }catch (IllegalArgumentException e){
                                System.out.println("Please enter the passenger passport number");
                            }
                        }while(selectedPassenger == null);

                        // select flight by flight number
                        Flight selectedFlight = null;
                        do{
                            // checks if the selected flight is registered in flights
                            try{
                                System.out.println("Enter flight number");
                                String flightNo = input.nextLine();

                                for(int j = 0; j < flights.length; j++){
                                    if(flights[j].getFlightNumber().equalsIgnoreCase(flightNo)){
                                        selectedFlight = flights[j];
                                        break;
                                    }
                                }
                                if(selectedFlight == null){
                                    System.out.println("Flight not found with flight: "+flightNo);
                                }else if(selectedFlight.getAvailableSeats() <= 0){
                                    System.out.println("No seats available on this flight! Sorry");
                                    selectedFlight = null;
                                }
                            }catch(IllegalArgumentException e){
                                System.out.println("Please enter the flight number");
                            }
                        }while(selectedFlight == null);

                        // select airline employee by id
                        AirlineEmployee selectedAirlineEmployee = null;
                        do{
                            int empId = 0;
                            try{
                                System.out.println("Enter airline employee id for booking ");
                                empId = Integer.parseInt(input.nextLine());
                                for(int j= 0;j< airlineEmployees.length; j++){
                                    if(airlineEmployees[j].getEmployeeId() == empId){
                                        selectedAirlineEmployee = airlineEmployees[j];
                                        break;
                                    }
                                }
                                if(selectedAirlineEmployee == null){
                                    System.out.println("Employee not found with employee id: "+empId);
                                }
                            }catch(IllegalArgumentException e){
                                System.out.println("Please enter the employee id");
                            }
                        }while(selectedAirlineEmployee == null);

                        // update available seats and create a booking
                        selectedFlight.setAvailableSeats(selectedFlight.getAvailableSeats()-1);
                        Booking newBooking = new Booking(bookingId,selectedPassenger, selectedFlight, selectedAirlineEmployee,"CONFIRMED");

                        bookings[i] = newBooking;
                        System.out.println("Flight Booked successfully! Remaining seats: "+ selectedFlight.getAvailableSeats());
                    }
                break;
                // cancel a booking
                case 6:
                    if(bookings == null){
                        System.out.println("No bookings have been made yet !!");
                        break;
                    }
                    int cancelId = 0;

                    // validation of booking id entered which will be stored as cancel id
                    do{
                        try{
                            System.out.println("Enter booking id to cancel ");
                            cancelId = Integer.parseInt(input.nextLine());
                            if(cancelId < 1){
                                System.out.println("booking id to cancel can't be below 1");
                            }
                        }catch(NumberFormatException e){
                            System.out.println("booking id should be a number");
                        }
                    }while(cancelId<1);

                    boolean foundBooking = false;
                    for(int i = 0; i < bookings.length; i++){
                        if(bookings[i] != null && bookings[i].getBookingId() == cancelId){
                            foundBooking = true;
                            if(bookings[i].getBookingStatus().equals("CANCELLED")){
                                System.out.println("This booking is already cancelled");
                            }else{
                                bookings[i].setBookingStatus("CANCELLED");
                                bookings[i].getFlight().setAvailableSeats(bookings[i].getFlight().getAvailableSeats()+1);
                                System.out.println("Booking id "+ cancelId+ " cancelled successfully. Seat returned!" );
                            }
                            break;
                        }
                    }
                    if(!foundBooking){
                        System.out.println("Booking id not found with booking id "+cancelId);
                    }
                break;
                // view all airports
                case 7:
                    if(airports == null){
                        System.out.println("No airports have been registered yet !!");
                    }else{
                        System.out.println("All airports");
                        for(int i = 0; i < airports.length; i++){
                            System.out.println(airports[i].toString());
                        }
                    }
                break;
                // view all flights
                case 8:
                    if(flights == null){
                        System.out.println("No flights have been registered yet !!");
                    }else{
                        for(int i = 0; i < flights.length; i++){
                            System.out.println(flights[i].toString());
                        }
                    }
                break;
                // view all passengers
                case 9:
                    if(passengers == null){
                        System.out.println("No passengers have been registered yet !!");
                    }
                    else{
                        System.out.println("All passengers");
                        for(int i = 0; i < passengers.length; i++){
                            System.out.println(passengers[i].toString());
                        }
                    }
                break;
                // view all airline employees
                case 10:
                    if(airlineEmployees == null){
                        System.out.println("No airlines have been registered yet !!");
                    }else{
                        System.out.println("All airlines");
                        for(int i = 0; i < airlineEmployees.length; i++){
                            System.out.println(airlineEmployees[i].toString());
                        }
                    }
                break;
                // view all bookings
                case 11:
                    if(bookings == null){
                        System.out.println("No bookings have been registered yet !!");
                    }else{
                        System.out.println("All bookings");
                        for(int i = 0; i < bookings.length; i++){
                            System.out.println(bookings[i].toString());
                        }
                    }
                break;
                //search flight by flight number
                case 12:
                    if(flights == null){
                        System.out.println("No flights have been registered yet !!");
                        break;
                    }

                    int searchFlightId = -1;
                    // validation for flight id
                    do{
                        try{
                            System.out.println("Enter the flight id you want to look for");
                            searchFlightId = Integer.parseInt(input.nextLine());
                            if(searchFlightId < 1){
                                System.out.println("flight id to cancel can't be below 1");
                            }
                        }catch(NumberFormatException e){
                            System.out.println("flight id should be a number");
                        }
                    }while(searchFlightId<1);

                    boolean flightFound = false;
                    // search for the flight id found in registered flights
                    for(int i = 0; i < flights.length; i++){
                        if(flights[i] != null && flights[i].getFlightId() == searchFlightId){
                            System.out.println("Flight Found: "+ flights[i].toString());
                            flightFound = true;
                            break;
                        }
                    }
                    if(!flightFound){
                        System.out.println("Flight id not found with flight id "+searchFlightId);
                    }
                break;
                // search for passengers using the passport number
                case 13:
                    if(passengers == null){
                        System.out.println("No passengers have been registered yet !!");
                        break;
                    }
                    // enter the passenger id you want to find and it's validatio
                    int passengerId = -1;
                    do{
                        try{
                            System.out.println("Enter the passenger id you want to look for");
                            passengerId = Integer.parseInt(input.nextLine());
                            if(passengerId < 1){
                                System.out.println("passenger id can't be below 1");
                            }
                        }catch(NumberFormatException e){
                            System.out.println("passenger id should be a number");
                        }
                    }while(passengerId<1);
                    boolean passengerFound = false;
                    for(int i = 0; i < passengers.length; i++){
                        if(passengers[i] != null && passengers[i].getPassengerId() == passengerId){
                            System.out.println("Passenger Found: "+ passengers[i].toString());
                            passengerFound = true;
                            break;
                        }
                    }
                    if(!passengerFound){
                        System.out.println("Passenger id not found with passenger id "+passengerId);
                    }
                break;
                //search booking by by booking id
                case 14:
                    if(bookings == null){
                        System.out.println("No bookings have been registered yet !!");
                        break;
                    }
                    // entering the booking id and its validation
                    int bookingId = -1;
                    do{
                        try{
                            System.out.println("Enter the booking id you want to look for");
                            bookingId = Integer.parseInt(input.nextLine());
                            if(bookingId < 1){
                                System.out.println("booking id can't be below 1");
                            }
                        }catch(NumberFormatException e){
                            System.out.println("booking id should be a number");
                        }
                    }while(bookingId<1);

                    // searching using the for loop for the booking id
                    boolean bookingFound = false;
                    for(int i = 0; i < bookings.length; i++){
                        if(bookings[i] != null && bookings[i].getBookingId() == bookingId){
                            System.out.println("Booking Found: "+ bookings[i].toString());
                            bookingFound = true;
                            break;
                        }
                    }
                    if(!bookingFound){
                        System.out.println("Booking id not found with booking id "+bookingId);
                    }
                break;
                // checking avaialable seats
                case 15:
                    if(flights == null){
                        System.out.println("No flights have been registered yet !!");
                        break;
                    }
                    // flight id and it's validation
                    int  flightId = -1;
                    do{
                        try{
                            System.out.println("Enter the flight id you want to look for the available seats");
                            flightId = Integer.parseInt(input.nextLine());
                            if(flightId < 1){
                                System.out.println("flight id can't be below 1");
                            }
                        }catch(NumberFormatException e){
                            System.out.println("flight id should be a number");
                        }
                    }while(flightId<1);

                    // searching for the available seats for the flight id
                    boolean foundflight = false;
                    for(int i = 0; i < flights.length; i++){
                        if(flights[i] != null && flights[i].getFlightId() == flightId){
                            System.out.println("Flight Found: "+ flights[i].getFlightId()+ " Available seats "+ flights[i].getAvailableSeats());
                            foundflight = true;
                            break;
                        }
                    }
                    if(!foundflight){
                        System.out.println("Flight id not found with flight id "+flightId);
                    }
                break;
                // end point for the system if you want to exit
                case 16:
                    System.out.println("Thank for visiting our system");
                break;
            }

        }
        input.close();
    }
}
