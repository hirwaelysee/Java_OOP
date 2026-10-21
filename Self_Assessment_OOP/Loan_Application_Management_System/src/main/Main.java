package main;

import java.util.Scanner;

import bankBranch.BankBranch;
import customer.Customer;
import guarantor.Guarantor;
import loanApplication.LoanApplication;
import loanOfficer.LoanOfficer;
import loanProduct.LoanProduct;
import loanRepayment.LoanRepayment;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("================= Welcome to Loan Application Management System ======================");
        int choice = -1;

        do {

            try{
                System.out.println("1. Register Bank Branch");
                System.out.println("2. Register Customer");
                System.out.println("3. Register Loan Officer");
                System.out.println("4. Register Loan Product");
                System.out.println("5. Register Guarantor");
                System.out.println("6. Submit Loan Application");
                System.out.println("7. Review Loan Application");
                System.out.println("8. Approve / Reject Loan Application");
                System.out.println("9. Record Loan Repayment");
                System.out.println("10. View Loan Summary / Records");
                System.out.println("0. Exit");
                System.out.println("Enter the front number for the service");
                choice = Integer.parseInt(input.nextLine());

                switch (choice) {
                    case 0:
                        System.out.println("Thank you for using the our system !!");
                    break;

                    // register bank branch
                    case 1:
                        int numberOfBankBranches = 0;
                        BankBranch[] bankBranches = new BankBranch[numberOfBankBranches];
                        // validation for number of bank branches
                        do{
                            try{
                                System.out.println("Enter number of bank branches you want to register : ");
                                numberOfBankBranches = Integer.parseInt(input.nextLine());

                                if(numberOfBankBranches < 1){
                                    System.out.println("Please enter a number greater than 1");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Please enter a valid number");
                            }
                        }while(numberOfBankBranches<1);

                        for(int i=0; i<numberOfBankBranches; i++){

                            // inputting branch id
                            int branchId = 0;
                            do{
                                try{
                                    System.out.println("Enter branch id you want to register : ");
                                    branchId = Integer.parseInt(input.nextLine());

                                    if(branchId <1){
                                        System.out.println("Please enter a number greater than 1");
                                    }

                                }catch (NumberFormatException e){
                                    System.out.println("Please enter a number greater than 1 and valid number");
                                }
                            }while(branchId<1);

                            // branch name
                            String branchName = "";
                            do {

                                System.out.println("Enter branch name you want to register : ");
                                branchName = input.nextLine();

                                if(branchName.isEmpty()){
                                    System.out.println("Please enter a valid name");
                                }

                            }while(branchName.isEmpty());

                            // branch code
                            String  branchCode = " ";
                            do{

                                System.out.println("Enter branch code you want to register : ");
                                branchCode = input.nextLine();

                                if(branchCode.isEmpty()){
                                    System.out.println("Please enter a valid code");
                                }

                            }while(branchCode.isEmpty());

                            // branch location
                            String branchLocation = "";

                            do{
                                System.out.println("Enter branch location you want to register : ");
                                branchLocation = input.nextLine();

                                if(branchLocation.isEmpty()){
                                    System.out.println("Please enter a valid location");
                                }

                            }while(branchLocation.isEmpty());

                            // branchManager
                            String branchManager = "";
                            do{
                                System.out.println("Enter branch Manager for the "+ branchName +" you want to register : ");
                                branchManager = input.nextLine();

                                if(branchManager.isEmpty()){
                                    System.out.println("Please Enter a valid branch manager");
                                }
                            }while(branchManager.isEmpty());

                            BankBranch obj = new BankBranch(branchId, branchName,branchCode, branchLocation, branchManager);
                            bankBranches[i] = obj;

                        }
                        // displaying registered bank branches
                        for(int i=0; i<bankBranches.length; i++){
                            System.out.println("Registered Branch: "+ i+1);
                            bankBranches[i].getBranchInformation();
                        }
                    break;

                    // register customer
                    case 2:
                        // validation of number of employees
                        int numberOfCustomers = 0;
                        // validation of number of employees
                        do{
                            try{
                                System.out.println("Enter the number of customers you want to register : ");
                                numberOfCustomers = Integer.parseInt(input.nextLine());

                                if(numberOfCustomers < 1){
                                    System.out.println("Please enter a number greater than 1");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Please enter a number and it should be greater than 1");
                            }
                        }while(numberOfCustomers<1);
                        Customer[] customers = new Customer[numberOfCustomers];

                        // registering multiple customers
                        for(int i=0; i<numberOfCustomers; i++){
                            System.out.println("Enter the information for "+(i+1)+" customer");
                            //customer id validation
                            int customerId = 0;
                            do{
                                try{
                                    System.out.println("Enter customer id you want to register : ");
                                    customerId = Integer.parseInt(input.nextLine());
                                    if(customerId<1){
                                        System.out.println("Please enter a number greater than 1");
                                    }
                                }catch(NumberFormatException e){
                                    System.out.println("Please enter a number greater than 1");
                                }
                            }while(customerId<1);

                            // customer name validation
                            String customerName = "";
                            do {
                                System.out.println("Enter customer name you want to register : ");
                                customerName = input.nextLine();

                                if(customerName.isEmpty()){
                                    System.out.println("Please enter a customer name !!");
                                }
                            }while(customerName.isEmpty());

                            // customer email validation

                            int receiver1 = 0;
                            do{
                                try{
                                    System.out.println("Enter 1 if you want to enter your email and monthly income : ");
                                    System.out.println("Enter 2 if you don't want to enter your email and monthly income : ");
                                    receiver1 = Integer.parseInt(input.nextLine());

                                    if(receiver1<1 || receiver1>2){
                                        System.out.println("Please enter a number between 1 or 2");
                                    }
                                }catch (NumberFormatException e){
                                    System.out.println("Please enter a number between 1 or 2");
                                }
                            }while(receiver1<1);

                            String customerEmail = "";
                            if(receiver1==1){
                                do {
                                    System.out.println("Enter customer email you want to register : ");
                                    customerEmail = input.nextLine();

                                    if(customerEmail.isEmpty()){
                                        System.out.println("Please enter a customer email !!");
                                    }
                                }while(customerEmail.isEmpty());
                            }
                            else{
                                customerEmail = " ";
                                System.out.println("There is no issue with leaving your customer email");
                            }

                            // customer age
                            int age = 0;
                            do{
                                try{
                                    System.out.println("Enter age for the customer : ");
                                    age = Integer.parseInt(input.nextLine());

                                    if(age < 1 || age > 150){
                                        System.out.println("Please enter a valid age");
                                    }
                                }catch(NumberFormatException e){
                                    System.out.println("Please age must be a number between 1 and 150");
                                }
                            }while(age<1 || age>150);

                            // monthly income
                            double monthlyIncome = 0;


                            if(receiver1 == 1){
                                do{
                                    try{
                                        System.out.println("Enter monthly income for the customer : ");
                                        monthlyIncome = Double.parseDouble(input.nextLine());
                                        if(monthlyIncome<1){
                                            System.out.println("Enter a valid monthly income it can't be less than 1");
                                        }
                                    }catch(NumberFormatException e){
                                        System.out.println("Please enter a valid income");
                                    }
                                }while(monthlyIncome<1);
                            }else{
                                monthlyIncome = 0.0;
                                System.out.println("There is no issue for not sharing your monthly income");
                            }

                            Customer obj1;
                            if(receiver1 == 1){
                                obj1 = new Customer(customerId, customerName, customerEmail, age, monthlyIncome);
                            }else{
                                obj1 = new Customer(customerId, customerName, age);
                            }

                            customers[i] = obj1;
                        }

                    break;

                    // register loan officer
                    case 3:
                        int numberOfLoanOfficers = 0;
                        // validation for number of loan officers
                        do{
                            try{
                                System.out.println("Enter number of loan officers you want to register : ");
                                numberOfLoanOfficers = Integer.parseInt(input.nextLine());

                                if(numberOfLoanOfficers < 1){
                                    System.out.println("Please enter a number greater than 1");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Please enter a valid number");
                            }
                        }while(numberOfLoanOfficers<1);

                        LoanOfficer[] loanOfficers = new LoanOfficer[numberOfLoanOfficers];

                        for(int i=0; i<numberOfLoanOfficers; i++){
                            System.out.println("Enter information for the officer "+(i+1)+" you want to register : ");
                            // inputting officer id
                            int officerId = 0;
                            do{
                                try{
                                    System.out.println("Enter officer id you want to register : ");
                                    officerId = Integer.parseInt(input.nextLine());

                                    if(officerId <1){
                                        System.out.println("Please enter a number greater than 1");
                                    }

                                }catch (NumberFormatException e){
                                    System.out.println("Please enter a number greater than 1 and valid number");
                                }
                            }while(officerId<1);

                            // officer name
                            String officerName = "";
                            do {

                                System.out.println("Enter officer name you want to register : ");
                                officerName = input.nextLine();

                                if(officerName.isEmpty()){
                                    System.out.println("Please enter a valid name");
                                }

                            }while(officerName.isEmpty());

                            // officer Email
                            String  officerEmail = " ";
                            do{

                                System.out.println("Enter officer email you want to register : ");
                                officerEmail = input.nextLine();

                                if(officerEmail.isEmpty()){
                                    System.out.println("Please enter a valid email");
                                }

                            }while(officerEmail.isEmpty());

                            // years of experience
                            int yearsOfExperience = 0;
                            do{
                                try{
                                    System.out.println("Enter officer years of experience : ");
                                    yearsOfExperience = Integer.parseInt(input.nextLine());

                                    if(yearsOfExperience <0){
                                        System.out.println("Please enter a number greater than 1");
                                    }

                                }catch (NumberFormatException e){
                                    System.out.println("Please enter a number greater than 1 and valid number");
                                }
                            }while(yearsOfExperience<0);

                            // bank Branch

                            // inputting branch id
                            int branchId = 0;
                            do{
                                try{
                                    System.out.println("Enter branch id you want to register the officer to : ");
                                    branchId = Integer.parseInt(input.nextLine());

                                    if(branchId <1){
                                        System.out.println("Please enter a number greater than 1");
                                    }

                                }catch (NumberFormatException e){
                                    System.out.println("Please enter a number greater than 1 and valid number");
                                }
                            }while(branchId<1);

                            // branch name
                            String branchName = "";
                            do {

                                System.out.println("Enter branch name you want to register : ");
                                branchName = input.nextLine();

                                if(branchName.isEmpty()){
                                    System.out.println("Please enter a valid name");
                                }

                            }while(branchName.isEmpty());

                            // branch code
                            String  branchCode = " ";
                            do{

                                System.out.println("Enter branch code you want to register : ");
                                branchCode = input.nextLine();

                                if(branchCode.isEmpty()){
                                    System.out.println("Please enter a valid code");
                                }

                            }while(branchCode.isEmpty());

                            // branch location
                            String branchLocation = "";

                            do{
                                System.out.println("Enter branch location you want to register : ");
                                branchLocation = input.nextLine();

                                if(branchLocation.isEmpty()){
                                    System.out.println("Please enter a valid location");
                                }

                            }while(branchLocation.isEmpty());

                            // branchManager
                            String branchManager = "";
                            do{
                                System.out.println("Enter branch Manager for the "+ branchName +" you want to register the officer : ");
                                branchManager = input.nextLine();

                                if(branchManager.isEmpty()){
                                    System.out.println("Please Enter a valid branch manager");
                                }
                            }while(branchManager.isEmpty());

                            BankBranch obj = new BankBranch(branchId, branchName,branchCode, branchLocation, branchManager);

                            LoanOfficer officer = new LoanOfficer(officerId, officerName, officerEmail, yearsOfExperience, obj);
                            loanOfficers[i] = officer;

                        }
                        // displaying registered bank branches
                        for(int i=0; i<loanOfficers.length; i++){
                            System.out.println("==============================");
                            System.out.println("Registered LoanOfficer: "+ (i+1));
                            loanOfficers[i].displayLoanOfficerDetails();
                        }
                    break;


                    // register loan product
                    case 4:
                        // start here for the next time
                    break;
                    // register guarantor
                    case 5:
                    break;
                    // submit loan application
                    case 6:
                    break;
                    // review loan application
                    case 7:
                    break;
                    // approve and reject loan application
                    case 8:
                    break;
                    // record loan repayment
                    case 9:
                    break;
                    // view loan summary / records
                    case 10:
                    break;
                    default:
                        System.out.println("Invalid choice! Please select an option from 0 to 10");
                    break;
                }
            }
            catch(NumberFormatException e){
                System.out.println("Invalid Input Please Input a number from 0 to 10");
                input.nextLine();
            }

        }while(choice != 0);
    }
}
