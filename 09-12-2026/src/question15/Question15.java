package question15;

import java.util.Scanner;

public class Question15 {
    public static void main(String[] args) {
        //creation of input object
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number");
        double number = input.nextDouble();

        double sum = 0;

        while(number != 0){
            System.out.println("Enter a number");
            sum += number;
            number = input.nextDouble();
        }
        System.out.println("The sum is " + sum);

        input.close();
    }
}