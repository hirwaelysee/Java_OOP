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

    public  LoanApplication(int applicationId, Customer customer, LoanProduct loanProduct, Guarantor guarantor,double requestedAmount) {
        this.applicationId = applicationId;
        this.customer = customer;
        this.loanProduct = loanProduct;
        this.guarantor = guarantor;
        this.requestedAmount = requestedAmount;
    }

    // setters and getters for application id
    public int getApplicationId() {
        return applicationId;
    }
    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    // setters and getters for customer
    public Customer getCustomer() {
        return customer;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    //setters and getters loanProduct
    public LoanProduct getLoanProduct() {
        return loanProduct;
    }
    public void setLoanProduct(LoanProduct loanProduct) {
        this.loanProduct = loanProduct;
    }

    // getters and setters for guarantor
    public Guarantor getGuarantor() {
        return guarantor;
    }
    public void setGuarantor(Guarantor guarantor) {
        this.guarantor = guarantor;
    }

    // getters and setters for requested amount
    public double getRequestedAmount() {
        return requestedAmount;
    }
    public void setRequestedAmount(double requestedAmount) {
        this.requestedAmount = requestedAmount;
    }

    // loan application details
    public void displayLoanApplicationDetails(){
        System.out.println("======================================================");
        System.out.println("============== Loan Application Details ==============");
        System.out.println("======================================================");
        System.out.println("Application Id: " + applicationId);
        System.out.println("Customer Id: " + customer.getCustomerId());
        System.out.println("Customer Name: " + customer.getCustomerName());
        System.out.println("Customer Email: " + customer.getCustomerEmail());
        System.out.println("Loan Product Name: "+ loanProduct.getProductName());
        System.out.println("Guarantor Name: "+ guarantor.getGuarantorName());
        System.out.println("Guarantor Email: "+ guarantor.getGuarantorEmail());
        System.out.println("Requested Amount: "+ requestedAmount);
        System.out.println("=======================================================");
    }


}
