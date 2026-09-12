/*
Calculate the factorial of a number using a loop (still inside main). 
*/
package Numbers_Arthmetic_Challenges.question4;
import java.util.Scanner;

class Factorial{
    private int numb;
    private int sum = 1;

    public Factorial(int num){
        this.numb = num;
    }

    public int calc(){
        for(int i=this.numb; i>=1 ;i--){
            sum *= i;
        }
        return sum;
    }
}
public class Question4 {
    public static void main(String[] args) {
        //creation of classes.
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter a number to find it's factorial!");
        int num = input.nextInt();

        Factorial obj = new Factorial(num);
        System.out.println("The factorial is: " + obj.calc());

        input.close();
    }
}
