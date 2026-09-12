package question10;

import  java.util.Scanner;

public class Question10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number");
        int number = input.nextInt();

        for(int i = 1; i <= number; i++){
            System.out.println(i);
        }
        input.close();
    }
}