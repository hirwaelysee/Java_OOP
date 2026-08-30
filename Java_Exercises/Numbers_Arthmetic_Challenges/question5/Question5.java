/*
Determine if a number is prime (without using a function).
*/
package Numbers_Arthmetic_Challenges.question5;

import java.util.Scanner;

class prime{
    private int num;

    public prime(int num){
        this.num = num;
    }

    public void primeNumber(){
        int divisor = 0;
        for(int i = 1; i<=this.num; i++){
            if(num % i == 0) {
                divisor += 1;
            }
        }
        if(divisor == 2) {
            System.out.println(this.num + " is a prime number");
        }else{
            System.out.println(this.num + " is not a prime number");
        }
    }
}

public class Question5 {
    public static void main(String[] args) {
        //creation of objects
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number to find whether it is a prime number: ");
        int num = input.nextInt();

        prime obj = new prime(num);
        obj.primeNumber();

        input.close();
    }
}
