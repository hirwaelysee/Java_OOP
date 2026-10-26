package main;

import java.util.Scanner;

import hotel_Booking.HotelBooking;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        HotelBooking[] hotels = new HotelBooking[100];
        // number of bookings
        System.out.println("Welcome to Hotel Booking System");
        int choice = -1;
        do{
            System.out.println("Enter 1 to register hotel bookings");
            System.out.println("Enter 2 to view the hotel information");
            System.out.println("Enter 3 to exit the system");

            // choice
            do{
                try{
                    choice = Integer.parseInt(input.nextLine());
                    if(choice < 1 || choice > 3){
                        System.out.println("Please enter a valid choice it should be between 1 and 3");
                    }
                }catch(NumberFormatException e){
                    System.out.println("Invalid input Please enter a number");
                }
            }while(choice < 1 || choice > 3);

            switch(choice){
                case 1:
                    // statements of the system

                    System.out.println("Welcome to our Hotel Booking System");

                    int numberOfBookings = -1;
                    do{
                        try{
                            System.out.println("Enter the number of booking you want to make");
                            numberOfBookings= Integer.parseInt(input.nextLine());

                            if(numberOfBookings < 1){
                                System.out.println("Please enter a number greater than 0");
                            }
                        }catch (NumberFormatException e){
                            System.out.println("Invalid input Please enter a number");
                        }
                    }while(numberOfBookings < 1);

                    hotels = new HotelBooking[numberOfBookings];
                    // creation of the arrays that stores objects of bookings

                    for(int i = 0; i < numberOfBookings; i++){
                        System.out.println("Enter details for the "+ (i+1) + " booking");
                        // hotel id

                        int bookingId = -1;

                        // validation for the hotel id
                        do{
                            try{
                                System.out.println("Enter Hotel Booking ID");
                                bookingId = Integer.parseInt(input.nextLine());

                                if(bookingId < 1){
                                    System.out.println("Booking Id can not be less than 1");
                                    System.out.println("Invalid Hotel Booking ID!! Please try again");
                                }

                                boolean isDuplicate = false;
                                for(int j = 0; j < i; j++){
                                    if(hotels[j].getBookingId() == bookingId){
                                        isDuplicate = true;
                                        break;
                                    }
                                }
                                if(isDuplicate){
                                    System.out.println("Hotel Booking ID already exists try again and insert a new id");
                                    bookingId = -1;
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Invalid Hotel Booking ID!! Please enter a number");
                            }

                        }while(bookingId<1);

                        // customer Name
                        String customerName = "";
                        do{
                            System.out.println("Enter Customer Name");
                            customerName = input.nextLine();
                            if(customerName.isEmpty()){
                                System.out.println("Customer Name can not be empty");
                            }
                        }while(customerName.isEmpty());

                        // roomtype part and it's validation
                        int RoomChoice = -1;
                        double roomPrice = 0;
                        String RoomType = "";

                        System.out.println("Enter the room type");
                        System.out.println("Enter 1 for Standard which cost $40 per night");
                        System.out.println("Enter 2 for Deluxe which cost $65");
                        System.out.println("Enter 3 for Executive Rooms which cost $100");

                        do{
                            try{
                                RoomChoice = Integer.parseInt(input.nextLine());
                                if(RoomChoice < 1 || RoomChoice > 3){
                                    System.out.println("Invalid input Please enter a number between 1 and 3");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Invalid input Please enter a number");
                            }
                        }while(RoomChoice < 1 || RoomChoice > 3);


                        switch(RoomChoice){
                            case 1:
                                RoomType = "Standard";
                                roomPrice = 40;
                            break;
                            case 2:
                                RoomType = "Deluxe";
                                roomPrice = 65;
                            break;
                            case 3:
                                RoomType = "Executive Rooms";
                                roomPrice = 100;
                            break;
                        }

                        // numberOf nights and it's validation
                        // for this system no number of nights can go below 2 or exceed 8
                        int numberOfNights = -1;
                        do{
                            try{
                                System.out.println("Enter number of Nights");
                                numberOfNights = Integer.parseInt(input.nextLine());

                                if(numberOfNights<2 || numberOfNights>8){
                                    System.out.println("Invalid number of Nights!! Number of nights can't go below 2 and above 8");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Please Enter a number between 2 and 8");
                            }

                        }while(numberOfNights<2 || numberOfNights>8);


                        //number of guests
                        // the hotel accepts from 1 up to 50 guests

                        int guestsNumber =-1;
                        do{
                            try{
                                System.out.println("Enter the number of guests you want: ");
                                guestsNumber = Integer.parseInt(input.nextLine());
                                if(guestsNumber<1 || guestsNumber>50){
                                    System.out.println("Invalid number of guests!! Guests should be betwee1");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Please enter a number");
                            }

                        }while(guestsNumber<1 || guestsNumber>50);

                        // costs and price
                        // deciding the price and discount according to the room choice
                        // and also number of nights and guests Number
                        double cost = 0.0;
                        double discount = 0.0;

                        // price decision according to the room choice, number of nights and guest numbers
                        // here the room choice will never be wrong because it's validation is done above
                        // when entering the room choice
                        switch(RoomChoice){
                            case 1:
                                if(guestsNumber>20){
                                    discount = 0.5;
                                    cost = 40*0.5*numberOfNights;
                                }else {
                                    discount = 0.3;
                                    cost = 40*0.3*numberOfNights;
                                }
                            break;
                            case 2:
                                if(guestsNumber>20){
                                    discount = 0.5;
                                    cost = 65*0.5*numberOfNights;
                                }else {
                                    discount = 0.3;
                                    cost = 65*0.3*numberOfNights;
                                }
                            break;
                            case 3:
                                if(guestsNumber>20){
                                    discount = 0.5;
                                    cost = 100*0.5*numberOfNights;
                                }else {
                                    discount = 0.3;
                                    cost = 100*0.3*numberOfNights;
                                }
                            break;
                        }

                        // creation of the object of Hotel Booking
                        HotelBooking obj1 = new HotelBooking(bookingId,customerName, RoomType, numberOfNights, numberOfBookings);

                        // setting the room price, discount and cost using the setters

                        obj1.setRoomPrice(roomPrice);
                        obj1.setDiscount(discount);
                        obj1.setTotalAmount(cost);
                        hotels[i] =  obj1;

                    }

//                    // displaying all booking information
//                    for(int i = 0; i < hotels.length; i++){
//                        System.out.println("======================================");
//                        System.out.println("Details for the "+ (i+1) + " booking");
//                        hotels[i].bookingDetails();
//                    }

                break;
                case 2:
                    if(hotels[0] == null){
                        System.out.println("Hotel Booking System is empty first register the hotel bookings");
                    }
                    for(int i = 0; i < hotels.length; i++){
                        hotels[i].bookingDetails();
                    }
                break;
                case 3:
                    System.out.println("Thank you for using visiting the Hotel Booking System");
                break;
                default:
                    System.out.println("Invalid choice. Try again and input a choice between 1 or 2 as shown in the instructions");
                break;
            }

        }while(choice != 3);
    }
}
