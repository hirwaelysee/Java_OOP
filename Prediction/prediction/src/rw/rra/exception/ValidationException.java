package rw.rra.exception;

import rw.rra.model.Declaration;
import rw.rra.model.Payment;
import rw.rra.model.TaxAccount;
import rw.rra.model.Taxpayer;

import java.util.ArrayList;

public class ValidationException extends Exception {
    public ValidationException(String message) {
        super(message);
    }

    public static String validateTin(String input, ArrayList<Taxpayer> list) throws InvalidTaxpayerException, DuplicateTinException {
        String tin = input.trim();
        if (tin.isEmpty()) {
            throw new InvalidTaxpayerException("Error: TIN can not be left empty. Please try again.");
        }
        if (!tin.matches("\\d+")) {
            throw new InvalidTaxpayerException("Error: TIN must contain digits only (no letters, spaces or symbols). Please try again.");
        }
        if (tin.length() != 10) {
            throw new InvalidTaxpayerException("Error: TIN must contain exactly 10 digits, you entered "
                    + tin.length() + " digits. Please try again.");
        }

        for (Taxpayer t : list) {
            if (t.getTaxpayerTin().equals(tin)) {
                throw new DuplicateTinException("Error: A taxpayer with TIN " + tin + " is already registered.");
            }
        }
        return tin;
    }

    public static String validateName(String input) throws InvalidTaxpayerException {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidTaxpayerException("Error: Name can not be left empty.");
        }
        String name = input.trim();
        if (name.length() > 30) {
            throw new InvalidTaxpayerException("Error: Name must not exceed 30 characters.");
        }
        if (!name.matches("[a-zA-Z ]+")) {
            throw new InvalidTaxpayerException("Error: Name must contain letters only (no digits or symbols).");
        }
        return name;
    }

    public static int validateAge(String input) throws InvalidTaxpayerException {
        int age;
        try {
            age = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new InvalidTaxpayerException("Error: Age must be a whole number.");
        }
        if (age <= 18) {
            throw new InvalidTaxpayerException("Error: Taxpayer must be older than 18.");
        }
        if (age > 120) {
            throw new InvalidTaxpayerException("Error: Age can not be more than 120.");
        }
        return age;
    }

    public static String validatePhone(String input) throws InvalidTaxpayerException {
        if (input == null || input.trim().isEmpty()) {
            return "Not provided";
        }
        String phone = input.trim();
        if (!phone.matches("\\d{10}")) {
            throw new InvalidTaxpayerException("Error: Phone number must contain exactly 10 digits.");
        }
        if (!phone.startsWith("07")) {
            throw new InvalidTaxpayerException("Error: Phone number must start with 07.");
        }
        return phone;
    }

    public static String validateEmail(String input) throws InvalidTaxpayerException {
        if (input == null || input.trim().isEmpty()) {
            return "Not provided";
        }
        String email = input.trim();
        if (!email.matches("[^@\\s]+@[^@\\s]+\\.[a-zA-Z]+")) {
            throw new InvalidTaxpayerException("Error: Email must look like name@example.com");
        }
        return email;
    }


    public static String validateAccountNumber(String input, ArrayList<TaxAccount> list) throws ValidationException {
        if (input == null || input.trim().isEmpty()) {
            throw new ValidationException("Error: Account number can not be left empty.");
        }
        String accountNumber = input.trim();
        if (accountNumber.contains(" ")) {
            throw new ValidationException("Error: Account number must not contain spaces.");
        }
        for (TaxAccount a : list) {
            if (a.getAccountNumber().equalsIgnoreCase(accountNumber)) {
                throw new ValidationException("Error: Account number " + accountNumber + " is already used.");
            }
        }
        return accountNumber;
    }

    public static String validateAccountTin(String input, ArrayList<Taxpayer> taxpayers, ArrayList<TaxAccount> accounts)
            throws RecordNotFoundException, DuplicateTinException {
        String tin = input.trim();
        boolean found = false;
        for (Taxpayer t : taxpayers) {
            if (t.getTaxpayerTin().equals(tin)) {
                found = true;
            }
        }
        if (!found) {
            throw new RecordNotFoundException("Error: No registered taxpayer has TIN " + tin);
        }
        for (TaxAccount a : accounts) {
            if (a.getTaxpayerTin().equals(tin)) {
                throw new DuplicateTinException("Error: This taxpayer already has a tax account.");
            }
        }
        return tin;
    }

    public static String validateTaxType(String input) throws ValidationException {
        String type = input.trim().toUpperCase();
        if (type.equals("VAT")) {
            return "VAT";
        } else if (type.equals("PAYE")) {
            return "PAYE";
        } else if (type.equals("INCOME") || type.equals("INCOME TAX")) {
            return "INCOME TAX";
        } else {
            throw new ValidationException("Error: Tax type must be VAT, PAYE or INCOME TAX. Other tax types are rejected.");
        }
    }


    public static String validateDeclarationId(String input, ArrayList<Declaration> list) throws ValidationException {
        if (input == null || input.trim().isEmpty()) {
            throw new ValidationException("Error: Declaration ID can not be left empty.");
        }
        String id = input.trim();
        if (id.contains(" ")) {
            throw new ValidationException("Error: Declaration ID must not contain spaces.");
        }
        for (Declaration d : list) {
            if (d.getDeclarationId().equalsIgnoreCase(id)) {
                throw new ValidationException("Error: Declaration ID " + id + " is already used.");
            }
        }
        return id;
    }

    public static double validateTaxableAmount(String input) throws ValidationException {
        double amount;
        try {
            amount = Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            throw new ValidationException("Error: Taxable amount must be a number.");
        }
        if (Double.isNaN(amount) || Double.isInfinite(amount)) {
            throw new ValidationException("Error: Taxable amount must be a real number.");
        }
        if (amount <= 0) {
            throw new ValidationException("Error: Taxable amount must be greater than zero.");
        }
        return amount;
    }


    public static String validatePaymentId(String input, ArrayList<Payment> list) throws ValidationException {
        if (input == null || input.trim().isEmpty()) {
            throw new ValidationException("Error: Payment ID can not be left empty.");
        }
        String id = input.trim();
        if (id.contains(" ")) {
            throw new ValidationException("Error: Payment ID must not contain spaces.");
        }
        for (Payment p : list) {
            if (p.getPaymentId().equalsIgnoreCase(id)) {
                throw new ValidationException("Error: Payment ID " + id + " is already used.");
            }
        }
        return id;
    }

    public static double validatePaymentAmount(String input, double balance) throws InvalidPaymentException {
        double amount;
        try {
            amount = Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            throw new InvalidPaymentException("Error: Payment amount must be a number.");
        }
        if (Double.isNaN(amount) || Double.isInfinite(amount)) {
            throw new InvalidPaymentException("Error: Payment amount must be a real number.");
        }
        if (amount <= 0) {
            throw new InvalidPaymentException("Error: Payment must be greater than zero.");
        }
        if (amount > balance) {
            throw new InvalidPaymentException("Error: Payment of " + amount + " is more than the balance of " + balance);
        }
        return amount;
    }

    public static String validatePaymentMethod(String input) throws ValidationException {
        String method = input.trim().toUpperCase();
        if (method.equals("MOMO")) {
            return "MoMo";
        } else if (method.equals("BANK")) {
            return "Bank";
        } else if (method.equals("CASH")) {
            return "Cash";
        } else {
            throw new ValidationException("Error: Payment method must be MoMo, Bank or Cash.");
        }
    }
}
