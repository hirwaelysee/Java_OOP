package Numbers_Arthmetic_Challenges.question6;

import java.util.Scanner;

class Greatest{
    private int num1;
    private int num2;
    private int num3;

    public Greatest(int num1, int num2, int num3){
        this.num1 = num1;
        this.num2 = num2;
        this.num3 = num3;
    }
    public void calc(){
        if (num1 >= num2 && num1 >= num3) {
            System.out.println(num1 + " is greatest");
        } else if (num2 >= num1 && num2 >= num3) {
            System.out.println(num2 + " is greatest");
        } else {
            System.out.println(num3 + " is greatest");
        }
    }

}

public class Question6{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        int num1 = input.nextInt();

        System.out.println("Enter the second number: ");
        int num2 = input.nextInt();

        System.out.println("Enter the third number: ");
        int num3 = input.nextInt();

        //call the constructor and the method to calculate the greatest.
        Greatest obj = new Greatest(num1,num2,num3);
        obj.calc();

        input.close();
    }
}
