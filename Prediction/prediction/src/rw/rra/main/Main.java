package rw.rra.main;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import rw.rra.exception.DuplicateTinException;
import rw.rra.exception.InvalidPaymentException;
import rw.rra.exception.InvalidTaxpayerException;
import rw.rra.exception.RecordNotFoundException;
import rw.rra.model.Declaration;
import rw.rra.model.Taxpayer;
import rw.rra.service.TaxService;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaxService service = new TaxService();
        int choice = -1;

        while (choice != 0) {
            System.out.println();
            System.out.println("===== RRA TAX MANAGEMENT SYSTEM =====");
            System.out.println("1. Register taxpayer");
            System.out.println("2. Register tax account");
            System.out.println("3. Submit declaration and calculate tax");
            System.out.println("4. Make payment");
            System.out.println("5. View taxpayer tax summary");
            System.out.println("6. List all taxpayers");
            System.out.println("7. Remove taxpayer");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number from the menu.");
                sc.nextLine();
                choice = -1;
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter TIN (10 digits): ");
                        String tin = sc.nextLine();
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter phone (or press Enter to skip): ");
                        String phone = sc.nextLine();
                        System.out.print("Enter email (or press Enter to skip): ");
                        String email = sc.nextLine();

                        Taxpayer taxpayer;
                        if (phone.isEmpty() && email.isEmpty()) {
                            taxpayer = new Taxpayer(tin, name, age);   // short constructor
                        } else {
                            taxpayer = new Taxpayer(tin, name, age, phone, email);
                        }

                        service.registerTaxpayer(taxpayer);
                        System.out.println("Taxpayer registered successfully.");
                    } catch (InputMismatchException e) {
                        System.out.println("Age must be a number.");
                        sc.nextLine();
                    } catch (InvalidTaxpayerException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (DuplicateTinException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Enter account number: ");
                        String accNo = sc.nextLine();
                        System.out.print("Enter taxpayer TIN: ");
                        String tin = sc.nextLine();
                        System.out.print("Enter tax type (VAT / PAYE / INCOME): ");
                        String type = sc.nextLine();

                        service.registerAccount(accNo, tin, type);
                        System.out.println("Tax account registered successfully.");
                    } catch (RecordNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (DuplicateTinException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (InvalidTaxpayerException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Enter declaration ID: ");
                        String declId = sc.nextLine();
                        System.out.print("Enter account number: ");
                        String accNo = sc.nextLine();
                        System.out.print("Enter taxable amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();

                        Declaration d = service.submitDeclaration(declId, accNo, amount);
                        System.out.println("Declaration saved.");
                        System.out.println("Declared tax: " + d.getDeclaredTax());
                        System.out.println("Declared tax (int): " + (int) d.getDeclaredTax());
                    } catch (InputMismatchException e) {
                        System.out.println("Amount must be a number.");
                        sc.nextLine();
                    } catch (RecordNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (InvalidPaymentException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (DuplicateTinException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        System.out.print("Enter payment ID: ");
                        String payId = sc.nextLine();
                        System.out.print("Enter declaration ID: ");
                        String declId = sc.nextLine();
                        System.out.println("Current balance: " + service.getBalance(declId));
                        System.out.print("Enter amount to pay: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Enter payment method (MoMo / Bank / Cash): ");
                        String method = sc.nextLine();

                        service.makePayment(payId, declId, amount, method);
                        System.out.println("Payment recorded.");
                        System.out.println("New balance: " + service.getBalance(declId));
                    } catch (InputMismatchException e) {
                        System.out.println("Amount must be a number.");
                        sc.nextLine();
                    } catch (RecordNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (InvalidPaymentException e) {
                        System.out.println("Error: " + e.getMessage());
                    } finally {
                        System.out.println("Payment operation finished.");
                    }
                    break;

                case 5:
                    try {
                        System.out.print("Enter taxpayer TIN: ");
                        String tin = sc.nextLine();
                        service.displaySummary(tin);
                    } catch (RecordNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 6:
                    ArrayList<Taxpayer> list = service.getTaxpayers();
                    System.out.println("Registered taxpayers: " + list.size());
                    if (list.isEmpty()) {
                        System.out.println("No taxpayers yet.");
                    }
                    for (Taxpayer t : list) {
                        System.out.println(t);
                    }
                    break;

                case 7:
                    try {
                        System.out.print("Enter TIN to remove: ");
                        String tin = sc.nextLine();
                        service.removeTaxpayer(tin);
                        System.out.println("Taxpayer removed.");
                    } catch (RecordNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (InvalidTaxpayerException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
            }
        }

        sc.close();
    }
}
