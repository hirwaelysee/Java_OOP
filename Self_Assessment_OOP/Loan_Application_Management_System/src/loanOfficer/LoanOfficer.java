package loanOfficer;

import bankBranch.BankBranch;

public class LoanOfficer {
    private int officerId;
    private String officerName;
    private String officerEmail;
    private int yearsOfExperience;
    private BankBranch bankBranch;

    public LoanOfficer(int officerId, String officerName, String officerEmail, int yearsOfExperience,  BankBranch bankBranch) {
        this.officerId = officerId;
        this.officerName = officerName;
        this.officerEmail = officerEmail;
        this.yearsOfExperience = yearsOfExperience;
        this.bankBranch = bankBranch;
    }

    // setters and getters for officer id
    public int getOfficerId() {
        return officerId;
    }
    public void setOfficerId(int officerId) {
        this.officerId = officerId;
    }

    //setters and getters for officerName
    public String getOfficerName() {
        return officerName;
    }
    public void setOfficerName(String officerName) {
        this.officerName = officerName;
    }

    //setters and getters for officerEmail
    public String getOfficerEmail() {
        return officerEmail;
    }
    public void setOfficerEmail(String officerEmail) {
        this.officerEmail = officerEmail;
    }

    //setters and getters for yearsOfExperience
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }
    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public BankBranch getBankBranch() {
        return bankBranch;
    }
    public void setBankBranch(BankBranch bankBranch) {
        this.bankBranch = bankBranch;
    }

    // information for the loan officer
    public void displayLoanOfficerDetails() {
        System.out.println("=======================================");
        System.out.println("Loan Officer Information");
        System.out.println("=======================================");
        System.out.println("Officer Id: " + officerId);
        System.out.println("Officer Name: " + officerName);
        System.out.println("Officer Email: " + officerEmail);
        System.out.println("Years of Experience: " + yearsOfExperience);
        System.out.println("Bank Branch: " + bankBranch.getBranchName());
        System.out.println("=======================================");
    }
}
