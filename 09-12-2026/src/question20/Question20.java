package question20;

import java.util.Scanner;

public class Question20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int secretNumber = 0;

        int secret = 11;
        do{
            System.out.println("Enter a number to guess the secret number between 1 and 20");
            secretNumber = input.nextInt();

            if(secretNumber > secret){
                System.out.println("Too High");
            }else if(secretNumber < secret){
                System.out.println("Too Low");
            }else{
                System.out.println("Correct");
            }
        }while(secret != secretNumber);
    }
}