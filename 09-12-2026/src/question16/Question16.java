package question16;

import  java.util.Scanner;
public class Question16 {

    public static void main(String[] args) {
        //creation of objects
        Scanner input = new Scanner(System.in);

        int userPin = 0;

        int pin = 2026;

        do{
            System.out.println("Enter the correct pin");
            userPin = input.nextInt();

        }while(pin != userPin);

        System.out.println("Access Granted");

        input.close();
    }

}