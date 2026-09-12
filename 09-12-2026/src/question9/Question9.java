package question9;

import java.util.Scanner;

public class Question9 {
    public static void main(String[] args) {

        //creation of objects
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number");
        int number = input.nextInt();

        for (int i=1; i<=12; i++){
            System.out.println(number + " * " + i + " = " + (number * i));
        }
        input.close();
    }
}