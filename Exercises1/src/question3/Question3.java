package question3;

import java.util.Scanner;
public class Question3 {
    public static void main(String[] args) {
        //creation of scanner object.
        Scanner input = new Scanner(System.in);

        System.out.println("Enter an integer number");
        int num = input.nextInt();

        if(num>0){
            System.out.println("The number is positive");
        }else if(num<0){
            System.out.println("The number is negative" );
        }else{
            System.out.println("The number is zero");
        }
        input.close();
    }
}