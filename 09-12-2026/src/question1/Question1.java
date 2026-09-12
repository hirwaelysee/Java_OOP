package question1;

import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        //Creation of objects.
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a student name");
        String name = input.nextLine();

        System.out.println("Enter student age");
        int age = input.nextInt();

        System.out.println("Enter student registration number");
        int registration = input.nextInt();

        System.out.println("Enter student marks");
        double marks = input.nextDouble();

        System.out.println("Student name is " + name);
        System.out.println("Student age is " + age);
        System.out.println("Student registration number is " + registration);
        System.out.println("Student marks is " + marks);

        input.close();
    }
}
