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

    // getters and setters for getrepaymentid
    public int getRepaymentId() {
        return repaymentId;
    }

    public void setRepaymentId(int repaymentId) {
        this.repaymentId = repaymentId;
    }
    // getters and setters for loanApplication
    public LoanApplication getLoanApplication() {
        return loanApplication;
    }

    public void setLoanApplication(LoanApplication loanApplication) {
        this.loanApplication = loanApplication;
    }

    // getters and setters for repaymentAmount
    public double getRepaymentAmount() {
        return repaymentAmount;
    }
    public void setRepaymentAmount(double repaymentAmount) {
        this.repaymentAmount = repaymentAmount;
    }

    //getters and setters for repaymentDate
    public String getRepaymentDate() {
        return repaymentDate;
    }
    public void setRepaymentDate(String repaymentDate) {
        this.repaymentDate = repaymentDate;
    }

    // getters and setters for processed by
    public LoanOfficer getProcessedBy() {
        return processedBy;
    }
    public void setProcessedBy(LoanOfficer processedBy) {
        this.processedBy = processedBy;
    }


}

