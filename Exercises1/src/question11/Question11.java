package question11;

import  java.util.Scanner;

public class Question11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number");
        int number = input.nextInt();

        int sum = 0;
        for(int i = 1; i <= number; i++){
            sum = sum + i;
        }
        System.out.println("The sum is " + sum);
        input.close();
    }
}