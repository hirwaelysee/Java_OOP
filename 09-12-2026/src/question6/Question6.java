package question6;

import java.util.Scanner;
public class Question6{
    public static void main(String[] args) {
        //creation of objects.
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number");
        int num = input.nextInt();

        System.out.println((num %2 == 0)? "Even" : "Odd");

        input.close();
    }
}

