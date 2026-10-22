package loanProduct;

public class LoanProduct {
    private int productId;
    private String productName;
    private double interestRate;
    private double maximumLoanAmount;
    private int maximumRepaymentMonths;

    public LoanProduct(int productId, String productName, double interestRate, double maximumLoanAmount, int maximumRepaymentMonths) {
        this.productId = productId;
        this.productName = productName;
        this.interestRate = interestRate;
        this.maximumLoanAmount = maximumLoanAmount;
        this.maximumRepaymentMonths = maximumRepaymentMonths;
    }

    // setters and getters for productId
    public int getProductId() {
        return productId;
    }
    public void setProductId(int productId) {
        this.productId = productId;
    }

    // setters and getters for productName
    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    // setters and getters for interestRate
    public double getInterestRate() {
        return interestRate;
    }
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    // getters and setters for maximumLoanAmount
    public double getMaximumLoanAmount() {
        return maximumLoanAmount;
    }
    public void setMaximumLoanAmount(double maximumLoanAmount) {
        this.maximumLoanAmount = maximumLoanAmount;
    }

    // getters and setters for maximumRepaymentMonths
    public int getMaximumRepaymentMonths() {
        return maximumRepaymentMonths;
    }
    public void setMaximumRepaymentMonths(int maximumRepaymentMonths) {
        this.maximumRepaymentMonths = maximumRepaymentMonths;
    }

    // calculateRepayable method
    public double calculateRepayable(double principal){
        double simpleInterest = principal*(this.interestRate/100)*(this.maximumRepaymentMonths/12.0);
        return principal+simpleInterest;
    }

    // method overloading for calculating repayable
    public double calculateRepayable(double principal, double annualRate, int months){
        double simpleInterest= principal*(annualRate/100)*(months/12.0);
        return principal+simpleInterest;
    }

    // information for loan Product
    public void displayLoanProduct() {
        System.out.println("===================================================");
        System.out.println("Loan Officer Information");
        System.out.println("===================================================");
        System.out.println("Product Id: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Maximum Loan Amount: " + maximumLoanAmount);
        System.out.println("Maximum Repayment Months: " + maximumRepaymentMonths);
        System.out.println("=====================================================");
    }
}
