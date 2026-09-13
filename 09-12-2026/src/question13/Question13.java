package question13;

import java.util.Scanner;

public class Question13 {
    public static void main(String[] args) {
        //creation of object

        Scanner input = new Scanner(System.in);
        System.out.println("Enter number");
        int number = input.nextInt();

        while(number>=0){
            System.out.println(number);
            number--;
        }

        input.close();
    }
}