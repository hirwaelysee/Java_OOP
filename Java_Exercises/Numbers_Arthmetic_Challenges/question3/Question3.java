package Numbers_Arthmetic_Challenges.question3;

import java.util.Scanner;

class Average{
    private int num1;
    private int num2;
    private int num3;
    private int num4;
    private int num5;
    
    public Average(int num1, int num2, int num3, int num4, int num5){
        this.num1 = num1;
        this.num2 = num2;
        this.num3 = num3;
        this.num4 = num4;
        this.num5 = num5;
    }

    public void average(){
        System.out.println((this.num1 + this.num2 + this.num3 + this.num4 + this.num5)/5);
    }
}

public class Question3 {
    public static void main(String[] args) {
        //creation of objects
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter num1");
        int num1 = input.nextInt();
        System.out.println("Enter num2");
        int num2 = input.nextInt();
        System.out.println("Enter num3");
        int num3 = input.nextInt();
        System.out.println("Enter num4");
        int num4 = input.nextInt();
        System.out.println("Enter num5");
        int num5 = input.nextInt();
        
        Average obj = new Average(num1, num2, num3, num4, num5);
        
        System.out.print("The average is: ");
        obj.average();

        input.close();
    }    
}
