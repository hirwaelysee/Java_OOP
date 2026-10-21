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

                    Airport[] airports = new Airport[numberOfAirports];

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
                    Flight[] flights = new Flight[numberOfFlights];

                    for(int i = 0; i < numberOfFlights; i++){
                        // flight id
                        System.out.println("Enter details for "+ (i+1) + " flight");
                        String flightId = "";
                        do{
                            System.out.println("Enter flight's ID");
                            flightId = input.nextLine();
                            if(flightId.isEmpty()){
                                System.out.println("Please enter flight ID");
                            }
                        }while(flightId.isEmpty());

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

                    Passenger[] passengers = new Passenger[passengerCount];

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

                    AirlineEmployee[] airlineEmployees = new AirlineEmployee[numberOfAirlineEmployees];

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

                break;
                case 6:
                break;
                case 7:
                break;
                case 8:
                break;
                case 9:
                break;
                case 10:
                break;
                case 11:
                break;
                case 12:
                break;
                case 13:
                break;
                case 14:
                break;
                case 15:
                break;
                case 16:
                    System.out.println("Thank for visiting our system");
                break;
            }

        }
        input.close();
    }
}
