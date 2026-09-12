package question2;

import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {

        //creation of scanner object.
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the first number");
        double num1 = input.nextDouble();

        System.out.println("Enter the second number");
        double num2 = input.nextDouble();

        System.out.println("Enter the + for addition, - for subtraction, * for multiplication, / for division");
        char symbol = input.next().charAt(0);

        switch (symbol) {
            case '+' -> System.out.println("The sum of the numbers is " + (num1 + num2));
            case '-' -> System.out.println("The difference of the numbers is " + (num1 - num2));
            case '*' -> System.out.println("The product of the numbers is " + (num1 * num2));
            case '/' -> System.out.println("The division of the numbers is " + (num1 / num2));
        }
        input.close();
    }
}