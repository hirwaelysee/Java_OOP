package question4;

import java.util.Scanner;
public class Question4 {
    public static void main(String[] args) {
        //creation of input object.
        Scanner input = new Scanner(System.in);

        System.out.println("Enter marks out of 100");
        int marks = input.nextInt();

        System.out.println(marks>=50?" Pass ": " Fail ");

        input.close();
    }
}