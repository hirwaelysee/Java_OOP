package main;

import java.util.Scanner;
import hotel_Booking.HotelBooking;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // number of bookings
        System.out.println("Welcome to Hotel Booking System");
        int choice;
        do{
            System.out.println("Enter 1 to continue using the system");
            System.out.println("Enter 2 to exit the system");

            choice = Integer.parseInt(input.nextLine());

            switch(choice){
                case 1:
                    // statements of the system

                    System.out.println("Welcome to our Hotel Booking System");
                    System.out.println("Enter the number of booking you want to make");

                    int numberOfBookings = Integer.parseInt(input.nextLine());

                    // creation of the arrays that stores objects of bookings

                    HotelBooking[] hotels = new  HotelBooking[numberOfBookings];

                    for(int i = 0; i < numberOfBookings; i++){
                        System.out.println("Enter details for the "+ (i+1) + " booking");
                        // hotel id

                        int bookingId;

                        // validation for the hotel id
                        do{
                            System.out.println("Enter Hotel Booking ID");
                            bookingId = Integer.parseInt(input.nextLine());

                            if(bookingId < 1){
                                System.out.println("Booking Id can not be less than 1");
                                System.out.println("Invalid Hotel Booking ID!! Please try again");
                            }

                        }while(bookingId<1);

                        // customer Name
                        System.out.println("Enter Customer Name");
                        String customerName = input.nextLine();


                        // roomtype part and it's validation
                        int RoomChoice;
                        double roomPrice = 0;
                        String RoomType = "";

                        do{
                            System.out.println("Enter the room type");
                            System.out.println("Enter 1 for Standard which cost $40 per night");
                            System.out.println("Enter 2 for Deluxe which cost $65");
                            System.out.println("Enter 3 for Executive Rooms which cost $100");

                            RoomChoice = Integer.parseInt(input.nextLine());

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
                                default:
                                    System.out.println("Invalid choice!! Please try again and input choice between 1 and 3");
                                    break;
                            }

                        }while(RoomChoice < 1 || RoomChoice > 3);

                        // numberOf nights and it's validation
                        // for this system no number of nights can go below 2 or exceed 8
                        int numberOfNights;
                        do{
                            System.out.println("Enter number of Nights");
                            numberOfNights = Integer.parseInt(input.nextLine());

                            if(numberOfNights<2 || numberOfNights>8){
                                System.out.println("Invalid number of Nights!! Number of nights can't go below 2 and above 8");
                            }
                        }while(numberOfNights<2 || numberOfNights>8);


                        //number of guests
                        // the hotel accepts from 1 up to 50 guests

                        int guestsNumber;
                        do{
                            System.out.println("Enter the number of guests you want: ");
                            guestsNumber = Integer.parseInt(input.nextLine());
                            if(guestsNumber<1 || guestsNumber>50){
                                System.out.println("Invalid number of guests!! Guests should be betwee1");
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
                                if(numberOfNights<20 && guestsNumber>20){
                                    discount = 0.5;
                                    cost = 40*0.5*numberOfNights;
                                }else {
                                    discount = 0.3;
                                    cost = 40*0.3*numberOfNights;
                                }
                            break;
                            case 2:
                                if(numberOfNights<20 && guestsNumber>20){
                                    discount = 0.5;
                                    cost = 65*0.5*numberOfNights;
                                }else {
                                    discount = 0.3;
                                    cost = 65*0.3*numberOfNights;
                                }
                            break;
                            case 3:
                                if(numberOfNights<20 && guestsNumber>20){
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

                    // displaying all booking information
                    for(int i = 0; i < hotels.length; i++){
                        System.out.println("======================================");
                        System.out.println("Details for the "+ (i+1) + " booking");
                        hotels[i].bookingDetails();
                    }

                break;
                case 2:
                    System.out.println("Thank you for using visiting the Hotel Booking System");
                break;
                default:
                    System.out.println("Invalid choice. Try again and input a choice between 1 or 2 as shown in the instructions");
                break;
            }

        }while(choice != 2);
    }
}
