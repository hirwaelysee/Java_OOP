package loanRepayment;

import loanApplication.LoanApplication;
import loanOfficer.LoanOfficer;

public class LoanRepayment {
    private int repaymentId;
    private LoanApplication loanApplication;
    private double repaymentAmount;
    private String repaymentDate;
    private LoanOfficer processedBy;

    public LoanRepayment(int repaymentId, LoanApplication loanApplication, double repaymentAmount, String repaymentDate, LoanOfficer processedBy) {
        this.repaymentId = repaymentId;
        this.loanApplication = loanApplication;
        this.repaymentAmount = repaymentAmount;
        this.repaymentDate = repaymentDate;
        this.processedBy = processedBy;
    }

    public int getRepaymentId() {
        return repaymentId;
    }

    public void setRepaymentId(int repaymentId) {
        this.repaymentId = repaymentId;
    }

    public LoanApplication getLoanApplication() {
        return loanApplication;
    }

    public void setLoanApplication(LoanApplication loanApplication) {
        this.loanApplication = loanApplication;
    }

    public double getRepaymentAmount() {
        return repaymentAmount;
    }

    public void setRepaymentAmount(double repaymentAmount) {
        this.repaymentAmount = repaymentAmount;
    }

    public String getRepaymentDate() {
        return repaymentDate;
    }

    public void setRepaymentDate(String repaymentDate) {
        this.repaymentDate = repaymentDate;
    }

    public LoanOfficer getProcessedBy() {
        return processedBy;
    }

    public void setProcessedBy(LoanOfficer processedBy) {
        this.processedBy = processedBy;
    }

    public void displayRepaymentDetails() {
        System.out.println("=========================================");
        System.out.println("Repayment ID    : " + repaymentId);
        System.out.println("Application ID  : " + loanApplication.getApplicationId());
        System.out.println("Repayment Amount: " + repaymentAmount);
        System.out.println("Payment Date    : " + repaymentDate);
        System.out.println("Processed By    : " + processedBy.getOfficerName());
        System.out.println("=========================================");
    }
}