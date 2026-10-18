package main;

import employee.Employee;
import  java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        System.out.println("Welcome to Employee Management System");
        System.out.println("Hours to work in our company are 9 hours");
        System.out.println("Country tax rate is 30% of basic salary");


        do {
            System.out.println("Enter 1 to use the system");
            System.out.println("Enter 2 to exit the system");

            choice = Integer.parseInt(input.nextLine());
            if(choice == 2){
                break;
            }

            System.out.println("Enter the number of employees you want to register");
            int numberOfEmployees = Integer.parseInt(input.nextLine());

            Employee[] employees = new Employee[numberOfEmployees];

            for (int i=0; i<numberOfEmployees; i++){
                System.out.println("Enter the information for employee "+(i+1)+":");

                System.out.println("Enter "+(i+1)+" employee id");
                int id = Integer.parseInt(input.nextLine());

                System.out.println("Enter "+(i+1)+" employee name");
                String name = input.nextLine();

                System.out.println("Enter "+(i+1)+" employee department");
                String department = input.nextLine();

                System.out.println("Enter "+(i+1)+" employee basic salary");
                double basicSalary = Double.parseDouble(input.nextLine());

                System.out.println("Enter "+(i+1)+" employee hoursWorked");
                int hoursWorked = Integer.parseInt(input.nextLine());

                int overTimeHours = hoursWorked - 9;

                double tax =  (basicSalary * 30)/100;

                double netSalary = basicSalary - tax;

                Employee emp1 = new Employee(id, name, department, basicSalary,hoursWorked);

                emp1.setOvertimeHours(overTimeHours);
                emp1.setNetSalary(netSalary);
                emp1.setTax(tax);

                employees[i] = emp1;
            }

            // displaying employees information
            for(int i=0; i<employees.length; i++){
                employees[i].displayInformation();
            }

        }while(choice != 2);
    }
}
