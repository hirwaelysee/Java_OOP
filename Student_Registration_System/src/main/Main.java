package main;

import java.util.Scanner;
import student.Student;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int numberOfStudent;

        do{
            System.out.println("Enter the number of students you want to register they should be between 1 and 50");
            numberOfStudent = input.nextInt();

            if(numberOfStudent < 1 || numberOfStudent > 50){
                System.out.println("Number of students must be between 1 and 50");
            }
        }while(numberOfStudent<1 || numberOfStudent>50);

        Student[] studentObj = new Student[numberOfStudent];

        for(int i = 0; i < numberOfStudent; i++){

            System.out.println("Enter the information of student "+(i+1));
            System.out.println("Enter Student ID");
            int id = input.nextInt();
            input.nextLine();

            System.out.println("Enter Student Name");
            String name = input.nextLine();

            int age;
            // validation of student age
            do{
                System.out.println("Enter Student Age");
                age = input.nextInt();

                if (age < 16 || age > 60) {
                    System.out.println("Invalid Age please try again and input age between 16 and 60.");
                }

            }while(age < 16 || age > 60);

            input.nextLine();

            System.out.println("Enter Student Department");
            String department = input.nextLine();

            // validation for number of marks
            int numberOfMarks;
            do{
                System.out.println("How many marks do you want to insert");
                numberOfMarks = input.nextInt();

                if(numberOfMarks < 1 || numberOfMarks > 100) {
                    System.out.println("Invalid number of marks please input between 1 and 100 as number of marks");
                }

            }while(numberOfMarks < 1 || numberOfMarks > 100);


            //validation of marks input
            double[] marks = new double[numberOfMarks];

            // validation of marks
            for(int j = 0; j < numberOfMarks; j++) {
                do{
                    System.out.println("Enter Mark " + (j + 1));
                    marks[j] = input.nextDouble();
                    if(marks[j] < 0 || marks[j] > 100) {
                        System.out.println("Invalid mark number please input between 0 and 100");
                    }
                }while(marks[j] < 0 || marks[j] > 100);
            }

            Student std = new Student(id, name, age, department, marks);
            studentObj[i] = std;
        }

        //displaying information of students
        for(int i = 0; i < studentObj.length; i++){
            studentObj[i].displayStudentInformation();
        }

    input.close();
    }
}
