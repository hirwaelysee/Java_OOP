package rw.rra.main;

import rw.rra.exception.DuplicateTinException;
import rw.rra.exception.InvalidPaymentException;
import rw.rra.exception.InvalidTaxpayerException;
import rw.rra.exception.RecordNotFoundException;
import rw.rra.exception.ValidationException;
import rw.rra.model.Declaration;
import rw.rra.model.Payment;
import rw.rra.model.TaxAccount;
import rw.rra.model.Taxpayer;
import rw.rra.service.TaxService;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    static ArrayList<Taxpayer> taxpayers = new ArrayList<>();
    static ArrayList<TaxAccount> accounts = new ArrayList<>();
    static ArrayList<Declaration> declarations = new ArrayList<>();
    static ArrayList<Payment> payments = new ArrayList<>();

    static final String ACCEPTED = "Accepted.";

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            displayMenu();
            System.out.println("Enter your choice: ");
            String choice = input.nextLine().trim();
            switch (choice) {
                case "1":
                    registerTaxpayer();
                    break;
                case "2":
                    registerTaxAccount();
                    break;
                case "3":
                    submitDeclaration();
                    break;
                case "4":
                    makePayment();
                    break;
                case "5":
                    viewSummary();
                    break;
                case "6":
                    listTaxpayers();
                    break;
                case "7":
                    removeTaxpayer();
                    break;
                case "0":
                    running = false;
                    System.out.println("Thank you for using RRA Tax Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Error: Invalid choice. Choose a number from 0 to 7.");
            }
        }
        input.close();
    }

    static void displayMenu() {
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
    }


    static void registerTaxpayer() {
        String tin;
        while (true) {
            System.out.println("Enter TIN (10 digits): ");
            try {
                tin = ValidationException.validateTin(input.nextLine(), taxpayers);
                System.out.println(ACCEPTED);
                break;
            } catch (InvalidTaxpayerException e) {
                System.out.println(e.getMessage());
            } catch (DuplicateTinException e) {
                System.out.println(e.getMessage());
            }
        }

        String name;
        while (true) {
            System.out.println("Enter taxpayer name: ");
            try {
                name = ValidationException.validateName(input.nextLine());
                System.out.println(ACCEPTED);
                break;
            } catch (InvalidTaxpayerException e) {
                System.out.println(e.getMessage());
            }
        }

        int age;
        while (true) {
            System.out.println("Enter taxpayer age: ");
            try {
                age = ValidationException.validateAge(input.nextLine());
                System.out.println(ACCEPTED);
                break;
            } catch (InvalidTaxpayerException e) {
                System.out.println(e.getMessage());
            }
        }

        String phone;
        while (true) {
            System.out.println("Enter phone number (or press Enter to skip): ");
            try {
                phone = ValidationException.validatePhone(input.nextLine());
                System.out.println(ACCEPTED);
                break;
            } catch (InvalidTaxpayerException e) {
                System.out.println(e.getMessage());
            }
        }

        String email;
        while (true) {
            System.out.println("Enter email (or press Enter to skip): ");
            try {
                email = ValidationException.validateEmail(input.nextLine());
                System.out.println(ACCEPTED);
                break;
            } catch (InvalidTaxpayerException e) {
                System.out.println(e.getMessage());
            }
        }

        Taxpayer taxpayer;
        if (phone.equals("Not provided") && email.equals("Not provided")) {
            taxpayer = new Taxpayer(tin, name, age);
        } else {
            taxpayer = new Taxpayer(tin, name, age, phone, email);
        }
        taxpayers.add(taxpayer);

        System.out.println("Taxpayer registered successfully!");
        System.out.println(taxpayer);
    }

    static void registerTaxAccount() {
        if (taxpayers.isEmpty()) {
            System.out.println("Error: Register a taxpayer first (option 1).");
            return;
        }

        boolean someoneWithoutAccount = false;
        for (Taxpayer t : taxpayers) {
            if (TaxService.findAccountByTin(t.getTaxpayerTin(), accounts) == null) {
                someoneWithoutAccount = true;
            }
        }
        if (!someoneWithoutAccount) {
            System.out.println("Error: Every registered taxpayer already has a tax account.");
            return;
        }

        String tin;
        while (true) {
            System.out.println("Enter taxpayer TIN: ");
            try {
                tin = ValidationException.validateAccountTin(input.nextLine(), taxpayers, accounts);
                System.out.println(ACCEPTED);
                break;
            } catch (RecordNotFoundException e) {
                System.out.println(e.getMessage());
            } catch (DuplicateTinException e) {
                System.out.println(e.getMessage());
            }
        }

        String accountNumber;
        while (true) {
            System.out.println("Enter account number: ");
            try {
                accountNumber = ValidationException.validateAccountNumber(input.nextLine(), accounts);
                System.out.println(ACCEPTED);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        String taxType;
        while (true) {
            System.out.println("Enter tax type (VAT / PAYE / INCOME TAX): ");
            try {
                taxType = ValidationException.validateTaxType(input.nextLine());
                System.out.println(ACCEPTED);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        TaxAccount account = new TaxAccount(accountNumber, tin, taxType, "Active");
        accounts.add(account);
        System.out.println("Tax account " + accountNumber + " (" + taxType + ") registered successfully!");
    }


    static void submitDeclaration() {
        if (accounts.isEmpty()) {
            System.out.println("Error: Register a tax account first (option 2).");
            return;
        }

        String declarationId;
        while (true) {
            System.out.println("Enter declaration ID: ");
            try {
                declarationId = ValidationException.validateDeclarationId(input.nextLine(), declarations);
                System.out.println(ACCEPTED);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        TaxAccount account;
        while (true) {
            System.out.println("Enter account number: ");
            try {
                account = TaxService.findAccount(input.nextLine(), accounts);
                System.out.println(ACCEPTED);
                break;
            } catch (RecordNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }

        double taxableAmount;
        while (true) {
            System.out.println("Enter taxable amount: ");
            try {
                taxableAmount = ValidationException.validateTaxableAmount(input.nextLine());
                System.out.println(ACCEPTED);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        Declaration declaration = new Declaration(declarationId, account.getAccountNumber(), taxableAmount);

        double tax;
        String type = account.getTaxType();
        if (type.equals("VAT")) {
            tax = declaration.calculateTax(taxableAmount);          
        } else if (type.equals("PAYE")) {
            tax = declaration.calculateTax(taxableAmount, 0.15);   
        } else if (type.equals("INCOME TAX")) {
            tax = declaration.calculateTax(taxableAmount, 0.30);
        } else {
            System.out.println("Error: Tax type " + type + " is not supported.");
            return;
        }

        declaration.setDeclaredTax(tax);
        declarations.add(declaration);

        System.out.println("Declaration submitted successfully!");
        System.out.println("Tax type: " + type);
        System.out.println("Declared tax: " + declaration.getDeclaredTax());
        System.out.println("Declared tax (as int): " + (int) declaration.getDeclaredTax());
    }


    static void makePayment() {
        if (declarations.isEmpty()) {
            System.out.println("Error: Submit a declaration first (option 3).");
            return;
        }

        boolean somethingToPay = false;
        for (Declaration d : declarations) {
            if (TaxService.getBalance(d, payments) > 0) {
                somethingToPay = true;
            }
        }
        if (!somethingToPay) {
            System.out.println("Error: All declarations are already fully paid.");
            return;
        }

        String paymentId;
        while (true) {
            System.out.println("Enter payment ID: ");
            try {
                paymentId = ValidationException.validatePaymentId(input.nextLine(), payments);
                System.out.println(ACCEPTED);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        Declaration declaration;
        while (true) {
            System.out.println("Enter declaration ID: ");
            try {
                declaration = TaxService.findDeclaration(input.nextLine(), declarations);
                if (TaxService.getBalance(declaration, payments) <= 0) {
                    throw new InvalidPaymentException("Error: This declaration is already fully paid. Enter another one.");
                }
                System.out.println(ACCEPTED);
                break;
            } catch (RecordNotFoundException e) {
                System.out.println(e.getMessage());
            } catch (InvalidPaymentException e) {
                System.out.println(e.getMessage());
            }
        }

        double balance = TaxService.getBalance(declaration, payments);
        System.out.println("Current balance: " + balance);

        double amount;
        while (true) {
            System.out.println("Enter amount to pay: ");
            try {
                amount = ValidationException.validatePaymentAmount(input.nextLine(), balance);
                System.out.println(ACCEPTED);
                break;
            } catch (InvalidPaymentException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Payment attempt finished.");
            }
        }

        String method;
        while (true) {
            System.out.println("Enter payment method (MoMo / Bank / Cash): ");
            try {
                method = ValidationException.validatePaymentMethod(input.nextLine());
                System.out.println(ACCEPTED);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        Payment payment = new Payment(paymentId, declaration.getDeclarationId(), amount, method);
        payments.add(payment);

        System.out.println("Payment recorded successfully!");
        System.out.println("Updated balance: " + TaxService.getBalance(declaration, payments));
    }


    static void viewSummary() {
        if (taxpayers.isEmpty()) {
            System.out.println("Error: No taxpayer is registered yet.");
            return;
        }

        Taxpayer taxpayer;
        while (true) {
            System.out.println("Enter taxpayer TIN: ");
            try {
                taxpayer = TaxService.findTaxpayer(input.nextLine(), taxpayers);
                break;
            } catch (RecordNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }

        displaySummary(taxpayer);
    }

    static void displaySummary(Taxpayer taxpayer) {
        System.out.println();
        System.out.println("===== TAXPAYER TAX SUMMARY =====");
        System.out.println(taxpayer);

        TaxAccount account = TaxService.findAccountByTin(taxpayer.getTaxpayerTin(), accounts);
        if (account == null) {
            System.out.println("This taxpayer has no tax account yet.");
            return;
        }
        System.out.println("Account: " + account.getAccountNumber()
                + " | Tax type: " + account.getTaxType()
                + " | Status: " + account.getAccountStatus());

        boolean hasDeclaration = false;
        for (Declaration d : declarations) {
            if (d.getAccountNumber().equals(account.getAccountNumber())) {
                hasDeclaration = true;
                System.out.println("Declaration: " + d.getDeclarationId()
                        + " | Taxable amount: " + d.getTaxableAmount()
                        + " | Tax: " + d.getDeclaredTax()
                        + " | Tax (int): " + (int) d.getDeclaredTax()
                        + " | Paid: " + TaxService.getTotalPaid(d.getDeclarationId(), payments)
                        + " | Balance: " + TaxService.getBalance(d, payments));
            }
        }
        if (!hasDeclaration) {
            System.out.println("No declaration submitted yet.");
        }
    }



    static void listTaxpayers() {
        System.out.println();
        System.out.println("===== REGISTERED TAXPAYERS =====");
        if (taxpayers.isEmpty()) {
            System.out.println("No taxpayer is registered.");
        }
        for (Taxpayer t : taxpayers) {
            System.out.println(t);
        }
        System.out.println("Total number of taxpayers: " + taxpayers.size());
    }


    static void removeTaxpayer() {
        if (taxpayers.isEmpty()) {
            System.out.println("Error: No taxpayer is registered yet.");
            return;
        }

        Taxpayer taxpayer;
        while (true) {
            System.out.println("Enter TIN of the taxpayer to remove: ");
            try {
                taxpayer = TaxService.findTaxpayer(input.nextLine(), taxpayers);
                break;
            } catch (RecordNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }

        try {
            if (TaxService.findAccountByTin(taxpayer.getTaxpayerTin(), accounts) != null) {
                throw new InvalidTaxpayerException("Error: Can not remove " + taxpayer.getTaxpayerName()
                        + " because he/she has a tax account.");
            }
            taxpayers.remove(taxpayer);
            System.out.println("Taxpayer " + taxpayer.getTaxpayerName() + " removed successfully!");
        } catch (InvalidTaxpayerException e) {
            System.out.println(e.getMessage());
        }
    }
}
