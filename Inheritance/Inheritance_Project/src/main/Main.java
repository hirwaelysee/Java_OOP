package main;

import employee.Employee;
import fullTimeEmployee.FullTimeEmployee;
import partTimeEmployee.PartTimeEmployee;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        // creation of employeeList collection
        ArrayList<FullTimeEmployee> fullTimeEmployees =  new ArrayList<FullTimeEmployee>();
        ArrayList<PartTimeEmployee> partTimeEmployees =  new ArrayList<PartTimeEmployee>();
        ArrayList<Employee> employeeList =   new ArrayList<Employee>();

        boolean running = true;
        while(running){
            System.out.println("Enter 1 to register full time employees");
            System.out.println("Enter 2 to register part time employees");
            System.out.println("Enter 3 to display full time employees registered");
            System.out.println("Enter 4 to display part time employees registered");
            System.out.println("Enter 5 to display all employee registered");
            System.out.println("Enter 6 to exit the system");

            int choice = Integer.parseInt(input.nextLine());

            switch (choice){
                case 1:
                    System.out.println("Enter the full time employee Id");
                    int fullTimeEmployeeId = Integer.parseInt(input.nextLine());

                    System.out.println("Enter the full time employee name");
                    String fullTimeEmployeeName = input.nextLine();

                    System.out.println("Enter the full time employee department");
                    String fullTimeDepartment = input.nextLine();

                    System.out.println("Enter the monthly salary of the employee");
                    int fullTimeMonthlySalary = Integer.parseInt(input.nextLine());

                    FullTimeEmployee obj1 = new FullTimeEmployee(fullTimeEmployeeId, fullTimeEmployeeName, fullTimeDepartment, fullTimeMonthlySalary);
                    fullTimeEmployees.add(obj1);
                    employeeList.add(obj1);

                    System.out.println("Employee registered successfully !!");
                break;

                case 2:
                    System.out.println("Enter the Part time employee Id");
                    int partTimeEmployeeId = Integer.parseInt(input.nextLine());

                    System.out.println("Enter the part time employee name");
                    String partTimeEmployeeName = input.nextLine();

                    System.out.println("Enter the part time employee department");
                    String partTimeDepartment = input.nextLine();

                    System.out.println("Enter the part time hours worked employee");
                    double partTimeHoursWorked = Integer.parseInt(input.nextLine());

                    System.out.println("Enter the hourly rate of the part time employee");
                    double partTimeHourlyRate = Integer.parseInt(input.nextLine());

                    PartTimeEmployee obj2 = new PartTimeEmployee(partTimeEmployeeId, partTimeEmployeeName,partTimeDepartment,partTimeHoursWorked,partTimeHourlyRate);
                    partTimeEmployees.add(obj2);
                    employeeList.add(obj2);

                    System.out.println("Part time Employee registered successfully !!");
                break;

                case 3:
                    if(fullTimeEmployees.isEmpty()){
                        System.out.println("No full time employees registered");
                        break;
                    }
                    System.out.println("Full Time employees registered");
                    for (FullTimeEmployee fullTimeEmployee : fullTimeEmployees) {
                        fullTimeEmployee.displayInfo();
                    }
                break;

                case 4:
                    if(partTimeEmployees.isEmpty()){
                        System.out.println("No part time employees registered");
                        break;
                    }
                    System.out.println("Part time employees registered");
                    for (PartTimeEmployee partTimeEmployee : partTimeEmployees) {
                        partTimeEmployee.displayInfo();
                    }
                break;

                case 5:
                    if(employeeList.isEmpty()){
                        System.out.println("No employees registered");
                        break;
                    }
                    System.out.println("Employees registered");
                    for (Employee employee : employeeList) {
                        employee.displayInfo();
                    }
                break;

                case 6:
                    System.out.println("Exiting the program rara salama");
                    running = false;
                break;

                default:
                    System.out.println("please try again invalid input");
                break;
            }
        }

    }
}
