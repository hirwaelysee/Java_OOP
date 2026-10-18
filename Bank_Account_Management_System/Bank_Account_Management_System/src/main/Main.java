package main;

import java.util.Scanner;
import bankAccount.BankAccount;

public class Main {
    public static void main(String[] args) {
        // creation of the input object
        Scanner input = new Scanner(System.in);

        // how many accounts
        int numberOfAccounts;
        // validation for account to be created
        do {
            System.out.println("Enter the number of account you want to create 1-50 accounts are allowed");
            numberOfAccounts = input.nextInt();
            if (numberOfAccounts < 1 || numberOfAccounts > 50) {
                System.out.println("Please enter a number between 1 and 50");
            }
        }while (numberOfAccounts < 1 || numberOfAccounts > 50);

        BankAccount[] accounts = new BankAccount[numberOfAccounts];

        for (int i = 0; i<numberOfAccounts; i++) {
            // setting up account number

            System.out.println("Enter information for the account "+ (i+1) +":");
            System.out.println("Please enter the account number: ");
            int accountNumber = input.nextInt();
            input.nextLine();


            // setting up account name
            System.out.println("Please enter the account name: ");
            String accountName = input.nextLine();


            // setting up account pin
            int pin;
            String checker;
            do{
                System.out.println("Please enter the account pin and must be 4 numbers");
                pin = input.nextInt();

                checker = Integer.toString(pin);

                if(checker.length() != 4 || !checker.matches("[0-9]+")){
                    System.out.println("Invalid pin! Try again and input 4 digits numbers");
                }

            }while(checker.length() != 4 || !checker.matches("[0-9]+"));
            input.nextLine();

            // entering the balance
            double balance;
            do {
                System.out.println("Please Enter your balance");
                balance = input.nextDouble();
                if(balance < 0) {
                    System.out.println("Invalid balance! Try again balance can't be negative");
                }
            }while(balance<0);


            input.nextLine();

            // creation of the object

            BankAccount acc1 = new BankAccount(accountNumber, accountName, pin, balance);
            accounts[i] = acc1;
        }
        // same as using the for(int i=0; i<accounts.length; i++)
        //for(BankAccount acc : accounts){
        //    acc.accountInformation();
        //}

        // login part


        int choiceOfLogin;

        do{
            System.out.println("Enter 1 to login and access your information of a user");
            System.out.println("Enter 2 to exit the login: ");

            choiceOfLogin = Integer.parseInt(input.nextLine());


            switch(choiceOfLogin){
                case 1:
                    System.out.println("Now login to check the information of a certain account");
                    System.out.println("Enter your account number: ");
                    int accountNumber = Integer.parseInt(input.nextLine());
                    BankAccount selectedAccount = null;

                    // loop to get to check if the account number matches the input account number
                    for(int i=0;i<accounts.length;i++){
                        if(accounts[i].getAccountNumber() == accountNumber){
                            selectedAccount = accounts[i];
                            System.out.println("Account found!");
                            break;
                        }
                    }
                    // in case the selected account is not found the account is not found
                    if(selectedAccount == null){
                        System.out.println("Account not found!");
                    }

                    // in case selected account is found then we proceed with login part
                    if(selectedAccount != null){
                        int attempts = 0;
                        boolean loggedIn = false;

                        // using a while loop to loop over attempt condition and loggedIn condition
                        while(attempts < 3 && !loggedIn){
                            System.out.println("Please enter your pin");
                            int pin = Integer.parseInt(input.nextLine());

                            // if the pin is equal to the pin of the object which matches the account number
                            // then you will be logged in and the loggedIn will change to true and the loop stops

                            if(pin == selectedAccount.getPin()){
                                loggedIn = true;
                                System.out.println("You have logged in!");

                            }

                            // in case it doesn't match the selected the attempts will increment and if he/she
                            // exceeds 3 times it he attempts will finish
                            else{
                                attempts++;
                                System.out.println("Invalid pin! Try again");
                                System.out.println("Attempts remaining: "+(3 - attempts));
                            }
                        }

                        if(loggedIn){
                            int choice;

                            do{
                                System.out.println("Enter 1 to check the balance");
                                System.out.println("Enter 2 to deposit money");
                                System.out.println("Enter 3 to withdraw money");
                                System.out.println("Enter 4 to exit");

                                System.out.println("Please enter your choice");
                                choice = Integer.parseInt(input.nextLine());

                                switch (choice){
                                    case 1:
                                        selectedAccount.checkingBalance();
                                        break;
                                    case 2:
                                        System.out.println("Enter the amount of money you want to deposit");
                                        double amount = Double.parseDouble(input.nextLine());
                                        selectedAccount.deposit(amount);
                                        break;
                                    case 3:
                                        System.out.println("Enter the amount of money you want to withdraw");
                                        double towithdraw = Double.parseDouble(input.nextLine());
                                        selectedAccount.withdraw(towithdraw);
                                        break;
                                    case 4:
                                        System.out.println("You are logged out !!");
                                        break;
                                    default:
                                        System.out.println("Invalid choice! Try again");
                                        break;
                                }
                            }while(choice != 4);
                        }else{
                            System.out.println("Account has been locked too many incorrect attempts");
                        }
                    }
                break;

                case 2:
                    System.out.println("You are logged out!! ");
                    break;

                default:
                    System.out.println("Invalid choice! Try again");
                    break;
            }

        }while(choiceOfLogin != 2);
    }
}
