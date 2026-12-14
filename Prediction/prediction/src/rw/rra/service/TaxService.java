package rw.rra.service;

import java.util.ArrayList;

import rw.rra.exception.DuplicateTinException;
import rw.rra.exception.InvalidPaymentException;
import rw.rra.exception.InvalidTaxpayerException;
import rw.rra.exception.RecordNotFoundException;
import rw.rra.model.Declaration;
import rw.rra.model.Payment;
import rw.rra.model.TaxAccount;
import rw.rra.model.Taxpayer;

public class TaxService {

    // ArrayLists to keep the records (no fixed size like arrays)
    private ArrayList<Taxpayer> taxpayers = new ArrayList<>();
    private ArrayList<TaxAccount> accounts = new ArrayList<>();
    private ArrayList<Declaration> declarations = new ArrayList<>();
    private ArrayList<Payment> payments = new ArrayList<>();

    // ================= TAXPAYER =================

    public void registerTaxpayer(Taxpayer taxpayer) throws InvalidTaxpayerException, DuplicateTinException {
        String tin = taxpayer.getTaxpayerTin();

        // check the TIN has exactly 10 digits
        if (tin.length() != 10) {
            throw new InvalidTaxpayerException("TIN must have exactly 10 digits.");
        }
        for (int i = 0; i < tin.length(); i++) {
            if (!Character.isDigit(tin.charAt(i))) {
                throw new InvalidTaxpayerException("TIN must contain only digits.");
            }
        }

        // check the name
        if (taxpayer.getTaxpayerName().trim().isEmpty()) {
            throw new InvalidTaxpayerException("Name cannot be blank.");
        }

        // check the age
        if (taxpayer.getTaxpayerAge() <= 18) {
            throw new InvalidTaxpayerException("Taxpayer must be older than 18.");
        }

        // check duplicate TIN using a for loop
        for (Taxpayer t : taxpayers) {
            if (t.getTaxpayerTin().equals(tin)) {
                throw new DuplicateTinException("A taxpayer with TIN " + tin + " already exists.");
            }
        }

        taxpayers.add(taxpayer);
    }

    public Taxpayer findTaxpayer(String tin) throws RecordNotFoundException {
        for (int i = 0; i < taxpayers.size(); i++) {
            if (taxpayers.get(i).getTaxpayerTin().equals(tin)) {
                return taxpayers.get(i);
            }
        }
        throw new RecordNotFoundException("No taxpayer found with TIN " + tin);
    }

    public void removeTaxpayer(String tin) throws RecordNotFoundException, InvalidTaxpayerException {
        Taxpayer taxpayer = findTaxpayer(tin);

        // a taxpayer who has an account can not be removed
        for (TaxAccount a : accounts) {
            if (a.getTaxpayerTin().equals(tin)) {
                throw new InvalidTaxpayerException("Can not remove: this taxpayer has a tax account.");
            }
        }

        taxpayers.remove(taxpayer);
    }

    public ArrayList<Taxpayer> getTaxpayers() {
        return taxpayers;
    }

    // ================= TAX ACCOUNT =================

    public void registerAccount(String accountNumber, String tin, String taxType)
            throws RecordNotFoundException, DuplicateTinException, InvalidTaxpayerException {

        // the taxpayer must exist first
        findTaxpayer(tin);

        taxType = taxType.toUpperCase();
        if (!taxType.equals("VAT") && !taxType.equals("PAYE") && !taxType.equals("INCOME")) {
            throw new InvalidTaxpayerException("Tax type must be VAT, PAYE or INCOME.");
        }

        for (TaxAccount a : accounts) {
            if (a.getTaxpayerTin().equals(tin)) {
                throw new DuplicateTinException("This taxpayer already has a tax account.");
            }
            if (a.getAccountNumber().equals(accountNumber)) {
                throw new DuplicateTinException("Account number " + accountNumber + " is already used.");
            }
        }

        TaxAccount account = new TaxAccount(accountNumber, tin, taxType, "Active");
        accounts.add(account);
    }

    public TaxAccount findAccount(String accountNumber) throws RecordNotFoundException {
        for (TaxAccount a : accounts) {
            if (a.getAccountNumber().equals(accountNumber)) {
                return a;
            }
        }
        throw new RecordNotFoundException("No tax account found with number " + accountNumber);
    }

    public TaxAccount findAccountByTin(String tin) {
        for (TaxAccount a : accounts) {
            if (a.getTaxpayerTin().equals(tin)) {
                return a;
            }
        }
        return null;
    }

    // ================= DECLARATION =================

    public Declaration submitDeclaration(String declarationId, String accountNumber, double taxableAmount)
            throws RecordNotFoundException, InvalidPaymentException, DuplicateTinException {

        TaxAccount account = findAccount(accountNumber);

        if (taxableAmount <= 0) {
            throw new InvalidPaymentException("Taxable amount must be greater than 0.");
        }

        for (Declaration d : declarations) {
            if (d.getDeclarationId().equals(declarationId)) {
                throw new DuplicateTinException("Declaration ID " + declarationId + " is already used.");
            }
        }

        Declaration declaration = new Declaration(declarationId, accountNumber, taxableAmount);

        // choose the rate with if / else-if / else
        String type = account.getTaxType();
        double tax;
        if (type.equals("VAT")) {
            tax = declaration.calculateTax(taxableAmount);          // default 18%
        } else if (type.equals("PAYE")) {
            tax = declaration.calculateTax(taxableAmount, 0.15);    // overloaded method
        } else if (type.equals("INCOME")) {
            tax = declaration.calculateTax(taxableAmount, 0.30);
        } else {
            throw new InvalidPaymentException("Unknown tax type: " + type);
        }

        declaration.setDeclaredTax(tax);
        declarations.add(declaration);
        return declaration;
    }

    public Declaration findDeclaration(String declarationId) throws RecordNotFoundException {
        for (Declaration d : declarations) {
            if (d.getDeclarationId().equals(declarationId)) {
                return d;
            }
        }
        throw new RecordNotFoundException("No declaration found with ID " + declarationId);
    }

    // ================= PAYMENT =================

    public double getTotalPaid(String declarationId) {
        double total = 0;
        for (Payment p : payments) {
            if (p.getDeclarationId().equals(declarationId)) {
                total = total + p.getAmountPaid();
            }
        }
        return total;
    }

    public double getBalance(String declarationId) throws RecordNotFoundException {
        Declaration declaration = findDeclaration(declarationId);
        return declaration.getDeclaredTax() - getTotalPaid(declarationId);
    }

    public void makePayment(String paymentId, String declarationId, double amount, String method)
            throws RecordNotFoundException, InvalidPaymentException {

        double balance = getBalance(declarationId);

        if (amount <= 0) {
            throw new InvalidPaymentException("Payment must be greater than 0.");
        }
        if (amount > balance) {
            throw new InvalidPaymentException("Payment of " + amount + " is more than the balance of " + balance);
        }

        Payment payment = new Payment(paymentId, declarationId, amount, method);
        payments.add(payment);
    }

    // ================= SUMMARY =================

    public void displaySummary(String tin) throws RecordNotFoundException {
        Taxpayer taxpayer = findTaxpayer(tin);
        System.out.println("------ TAXPAYER SUMMARY ------");
        System.out.println(taxpayer);

        TaxAccount account = findAccountByTin(tin);
        if (account == null) {
            System.out.println("No tax account yet.");
            return;
        }
        System.out.println("Account: " + account.getAccountNumber() + " | Type: " + account.getTaxType()
                + " | Status: " + account.getAccountStatus());

        boolean found = false;
        for (Declaration d : declarations) {
            if (d.getAccountNumber().equals(account.getAccountNumber())) {
                found = true;
                double paid = getTotalPaid(d.getDeclarationId());
                double balance = d.getDeclaredTax() - paid;
                System.out.println("Declaration " + d.getDeclarationId()
                        + " | Taxable amount: " + d.getTaxableAmount()
                        + " | Tax: " + d.getDeclaredTax()
                        + " | Tax (int): " + (int) d.getDeclaredTax()
                        + " | Paid: " + paid
                        + " | Balance: " + balance);
            }
        }
        if (!found) {
            System.out.println("No declarations yet.");
        }
    }
}
