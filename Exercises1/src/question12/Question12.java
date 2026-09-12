package question12;

import java.util.Scanner;
public class Question12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number");
        int number = input.nextInt();

        for(int i = 1; i <= number; i++){
            if(i % 2 == 0){
                System.out.println("Even number " +i);
            }
//            else{
//                System.out.println("Odd number " +i);
//            }
        }
        input.close();
    }

}