package question18;

import java.util.Scanner;

public class Question18 {
    public static void main(String[] args) {

        //creation of object scanner.
        Scanner input = new Scanner(System.in);
        double balance = 1_000_000;

        System.out.println("Enter 1 to withdraw the money");
        System.out.println("Enter 2 to exit");
        int option = input.nextInt();

        System.out.println("Please enter the amount you want to withdraw");
        double withdrawAmount = input.nextDouble();


        while(withdrawAmount <= balance){
            balance  -= withdrawAmount;
            System.out.println("The remaining balance is: "+balance);

            System.out.println("Enter 1 to withdraw the money");
            System.out.println("Choose 2 to exit the program !!");
            option = input.nextInt();

            if(option == 1){
                System.out.println("Please enter the amount you want to withdraw");
                withdrawAmount = input.nextDouble();
            }else if(option == 2){
                System.out.println("Exiting the program !!");
                withdrawAmount = 0;
                break;
            }
        }
        //display this message only when the withdrawal balance is greater than the balance.
        if(withdrawAmount > balance){
            System.out.println("Insufficient balance");
        }
    }
}