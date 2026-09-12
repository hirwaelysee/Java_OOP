package Numbers_Arthmetic_Challenges.question1;

import java.util.Scanner;

class checker{
    private int num1;
    private int num2;

    // use of constructor.
    public checker(int num1, int num2){
        this.num1 = num1;
        this.num2 = num2;
    }

    public int sum(int num1,int num2){
        return num1+num2;
    }

    public int product(int num1,int num2){
        return num1*num2;
    }
    public double quotient(int num1,int num2){
        return num1/num2;
    }
    public int remainder(int num1,int num2){
        return num1%num2;
    }
    public void output(){
        System.out.println("The sum of two numbers is: "+ sum(num1, num2));
        System.out.println("The product of two numbers is: "+ product(num1, num2));
        System.out.println("The quotient of two numbers is: "+ quotient(num1, num2));
        System.out.println("The remainder of two numbers is: "+ remainder(num1, num2));
    }

}


public class Question1 {
    public static void main(String[] args) {
        
        // creation of objects
        Scanner input = new Scanner(System.in);
    
        System.out.println("Enter the first number");
        int num1 = input.nextInt();
    
        System.out.println("Enter the second number");
        int num2 = input.nextInt();
    
        checker obj = new checker(num1,num2);
        obj.output();
        
    }
    
}
