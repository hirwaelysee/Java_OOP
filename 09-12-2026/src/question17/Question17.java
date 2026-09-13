package question17;

import  java.util.Scanner;
public class Question17 {
    public static void main(String[] args) {
        //creation of input object
        Scanner input = new Scanner(System.in);

        int option = 0;


        do{
            System.out.println("Enter 1 for addition");
            System.out.println("Enter 2 for subtraction");
            System.out.println("Enter 3 for multiplication");
            System.out.println("Enter 4 for Exiting");

            option = input.nextInt();

            if(option == 4){
                System.out.println("Exiting the program !!");
                break;
            }

            System.out.println("Enter num1");
            int num1 = input.nextInt();
            System.out.println("Enter num2");
            int num2 = input.nextInt();

            switch (option){
                case 1 -> System.out.println("The sum is: "+ (num1+num2));
                case 2 -> System.out.println("The difference is: "+ (num1-num2));
                case 3 -> System.out.println("The multiplication is: "+ (num1*num2));
                default -> System.out.println("Invalid option");
            }
        }while(option != 4);
    }
}