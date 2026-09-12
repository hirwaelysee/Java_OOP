package question7;

import java.util.Scanner;

public class Question7 {
    public static void main(String[] args) {
        //creation of objects.
        Scanner input = new Scanner(System.in);

        System.out.println("Enter num1");
        int num1 = input.nextInt();
        System.out.println("Enter num2");
        int num2 = input.nextInt();
        System.out.println("Enter num3");
        int num3 = input.nextInt();

        if(num1 >num2 && num2>num3){
            System.out.println(num1 + " is the largest number.");
        }else if(num2>num1 && num2>num3){
            System.out.println(num2 + " is the largest number.");
        }else{
            System.out.println(num3 + " is the largest number.");
        }
        input.close();
    }
}