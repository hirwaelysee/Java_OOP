package Numbers_Arthmetic_Challenges.question2;

import java.util.Scanner;

// swap integers.
class SwapInt{
    private int num1;
    private int num2;

    public SwapInt(int num1, int num2){
        this.num1 = num1;
        this.num2 = num2;
    }

    public void Swap(){
        this.num1 = this.num1 + this.num2;
        this.num2 = this.num1 - this.num2;
        this.num1 = this.num1 - this.num2;
        System.out.println("Num1 is now: "+ this.num1+" and Num2 is now: "+this.num2);
    }
}

// swap strings.
class SwapStrings{
    private String string1;
    private String string2;

    public SwapStrings(String string1, String string2){
        this.string1 = string1;
        this.string2 = string2;
    }

    public void Exchange(){
        this.string1 = this.string1 + this.string2;
        this.string2 = this.string1.substring(0, this.string1.length() - this.string2.length());
        this.string1 = this.string1.substring(this.string2.length());
        System.out.println("String 1 is now: "+ this.string1+" and String 2 is now: "+this.string2);
    }
}

public class Question2 {
    public static void main(String[] args) {
        // creation of objects

        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter 1 if you want to swap strings.");
        System.out.println("Enter 2 if you want to swap integers");

        int choice = input.nextInt();

        input.nextLine();

        switch (choice) {
            case 1:

                System.out.println("Enter the first string to swap");
                String string1 = input.nextLine();

                System.out.println("Enter the second string to swap");
                String string2 = input.nextLine();

                SwapStrings str = new SwapStrings(string1, string2);
                str.Exchange();
                break;

            case 2:

                System.out.println("Enter the first number to swap");
                int num1 = input.nextInt(); 

                System.out.println("Enter the second number to swap");
                int num2 = input.nextInt();

                SwapInt holder = new SwapInt(num1, num2);
                holder.Swap();
                break;

            default:
                System.out.println("You Entered a wrong choice try again please!!!");
                break;
        }
        input.close();
    }
}
