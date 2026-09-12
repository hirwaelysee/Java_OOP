package question2;
import java.util.Scanner;

class Checkers{
    public static String checker(int num){
        return (num%2 == 0)?"The number is even":"The number is odd";
    }
}

public class Question2 {
    public static void main(String[] args) {
        // creation of the object.
        Scanner input = new Scanner(System.in);
        Checkers obj = new Checkers();

        System.out.println("Enter the number to check whether it is even or odd");
        int num = input.nextInt();

        System.out.println(Checkers.checker(num));
    }
    
}