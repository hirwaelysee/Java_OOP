package question5;

import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        //creation of input object.
        Scanner input = new Scanner(System.in);

        System.out.println("Enter marks between 0 and 100");
        int marks = input.nextInt();

        //using if statements
//        if(marks>=80 && marks<=100){
//            System.out.println("A");
//        }else if(marks>=70 && marks<=79){
//            System.out.println("B");
//        }else if(marks>=60 && marks<=69){
//            System.out.println("C");
//        }else if(marks>=50 && marks<=59){
//            System.out.println("D");
//        }else if(marks<50){
//            System.out.println("F");
//        }

        //using ternary operator.
        System.out.println((marks>=80 && marks<=100)?"A"
                            :(marks>=70 && marks<=79)?"B"
                            :(marks>=60 && marks<=69)?"C"
                            :(marks>=50 && marks<=59)?"D":"F"
        );

        input.close();
    }
}