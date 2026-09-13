package question14;

import java.util.Scanner;

public class Question14 {
    public static void main(String[] args) {
        //creation of objects.
        Scanner input = new Scanner(System.in);

        System.out.println("Enter A password");
        String password = input.nextLine();

        while(!password.equals("Java123")){
            System.out.println("Enter a password");
            password = input.nextLine();
        }

        System.out.println("Login Successful");
    }
}