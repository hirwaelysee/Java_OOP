package loanApplication;

import customer.Customer;
import guarantor.Guarantor;
import loanProduct.LoanProduct;

public class LoanApplication {
    private int applicationId;
    private Customer customer;
    private LoanProduct loanProduct;
    private Guarantor guarantor;
    private double requestedAmount;

    public LoanApplication(int applicationId, Customer customer, LoanProduct loanProduct, Guarantor guarantor, double requestedAmount) {
        this.applicationId = applicationId;
        this.customer = customer;
        this.loanProduct = loanProduct;
        this.guarantor = guarantor;
        this.requestedAmount = requestedAmount;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public LoanProduct getLoanProduct() {
        return loanProduct;
    }

    public void setLoanProduct(LoanProduct loanProduct) {
        this.loanProduct = loanProduct;
    }

    public Guarantor getGuarantor() {
        return guarantor;
    }

    public void setGuarantor(Guarantor guarantor) {
        this.guarantor = guarantor;
    }

    public double getRequestedAmount() {
        return requestedAmount;
    }

    public void setRequestedAmount(double requestedAmount) {
        this.requestedAmount = requestedAmount;
    }

    public void displayLoanApplicationDetails() {
        System.out.println("=========================================");
        System.out.println("Application ID      : " + applicationId);
        System.out.println("Customer Name       : " + customer.getCustomerName() + " (ID: " + customer.getCustomerId() + ")");
        System.out.println("Customer Income     : " + customer.getMonthlyIncome());
        System.out.println("Loan Product        : " + loanProduct.getProductName());
        System.out.println("Guarantor Name      : " + guarantor.getGuarantorName() + " (ID: " + guarantor.getGuarantorId() + ")");
        System.out.println("Guarantor Income    : " + guarantor.getMonthlyIncome());
        System.out.println("Requested Amount    : " + requestedAmount);
        System.out.println("=========================================");
    }
}