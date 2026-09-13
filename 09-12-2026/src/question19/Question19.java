package question19;

import java.util.Scanner;

public class Question19 {
    public static void main(String[] args) {
        //creation of scanner object
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number of students in the class");
        int nberStudents = input.nextInt();

        int countPassed = 0;
        int countFailed = 0;

        for(int i = 0; i < nberStudents; i++){
            System.out.println("Student " + (i+1) + " please enter your marks");
            double marks = input.nextDouble();
            if(marks>=50){
                countPassed++;
            }else{
                countFailed++;
            }
        }
        System.out.println("Total number of students: "+ nberStudents);
        System.out.println("Total number of students who passed: "+countPassed);
        System.out.println("Total number of students who failed: "+ countFailed);

    }
}