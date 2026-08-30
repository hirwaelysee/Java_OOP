//Check if a number is Armstrong (e.g., 153 → 1³+5³+3³=153).
package Numbers_Arthmetic_Challenges.question8;

import java.util.Scanner;

class Armstrong{
    private int num;
    public Armstrong(int num){
        this.num = num;
    }
    public void checker(){
        String str = String.valueOf(num);
        int[] digits = new int[str.length()];

        int sum = 0;
        for(int i=0; i< digits.length; i++){
            digits[i] = str.charAt(i) - '0';
            sum += Math.pow(digits[i],3);
        }
        System.out.println(
            sum == num
            ?"Armstrong number "+this.num
            : "Non-Armstrong number "+this.num
        );

    }

}

public class Question8 {
    public static void main(String[] args) {
        //creation of objects
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number to check if it is an Armstrong number");
        int num = input.nextInt();

        Armstrong obj = new Armstrong(num);
        obj.checker();

        input.close();
    }
}