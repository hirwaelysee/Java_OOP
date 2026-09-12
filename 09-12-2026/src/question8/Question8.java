package question8;

import java.util.Scanner;

public class Question8 {
    public static void main(String[] args) {
        //creation of objects.
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the name");
        String name = input.nextLine();

        System.out.println("Enter the number");
        int number = input.nextInt();

        if(number >= 18){
            System.out.println("The "+ name +" is eligible to vote !!");
        }
        else{
            int remaining = number - 18;
            System.out.println("The 3remaining age to vote is: "+remaining);
        }
        input.close();
    }
}