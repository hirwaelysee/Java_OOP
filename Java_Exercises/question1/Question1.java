package question1;
import  java.util.Scanner;

class checker {
    public String positivity(int num){
        String result = num>=0? "The number is positive": "The number is negative";
        return result;
    }
    
}

public class Question1{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number you want to check it's positivity!!");
        int num = input.nextInt();

        // Creation of the object
        checker obj = new checker();

        System.out.println(obj.positivity(num));
    }
}