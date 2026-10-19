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

                    // hotel id
                    System.out.println("Enter Hotel Booking ID");
                    String checker;

                    do{
                        int bookingId = Integer.parseInt(input.nextLine());
                        checker = Integer.toString(bookingId);

                        if(checker.length() != 4 || checker.matches("[0-9]+")){
                            System.out.println("Invalid Hotel ID!! Please try again");
                        }

                    }while(checker.length() != 4 || checker.matches("[0-9]+"));

                    // customer Name
                    System.out.println("Enter Customer Name");
                    String customerName = input.nextLine();


                    // roomtype part
                    int RoomChoice;
                    do{
                        System.out.println("Enter the room type");
                        System.out.println("Enter 1 for Standard");
                        System.out.println("Enter 2 for Deluxe");
                        System.out.println("Enter 3 for Executive Rooms");

                        RoomChoice = Integer.parseInt(input.nextLine());
                        String RoomType;

                        switch(RoomChoice){
                            case 1:
                                RoomType = "Standard";
                            break;
                            case 2:
                                RoomType = "Deluxe";
                            break;
                            case 3:
                                RoomType = "Executive Rooms";
                            break;
                            default:
                                System.out.println("Invalid choice!! Please try again");
                            break;
                        }

                    }while(RoomChoice < 1 || RoomChoice > 3);

                    // numberOf nights


                break;
                case 2:
                    System.out.println("Thank you for using visiting the Hotel Booking System");
                break;
                default:
                    System.out.println("Invalid choice. Try again");
                break;
            }
        }while(choice != 2);
        System.out.println("Enter the number bookings in the hotel you want to make");
        int bookingNumber = Integer.parseInt(input.nextLine());

        for(int i=0; i<bookingNumber; i++){

        }
    }
}
