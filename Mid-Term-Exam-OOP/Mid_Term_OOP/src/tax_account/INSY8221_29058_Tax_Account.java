package tax_account;

public class INSY8221_29058_Tax_Account {
    private String accountNumber;
    private String taxpayerTin;
    private String taxType;
    private String accountStatus;

    public INSY8221_29058_Tax_Account(String accountNumber, String taxpayerTin, String taxType, String accountStatus) {
        this.accountNumber = accountNumber;
        this.taxpayerTin = taxpayerTin;
        this.taxType = taxType;
        this.accountStatus = accountStatus;
    }

    // setter and getters
    public String getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    public String getTaxpayerTin() {
        return taxpayerTin;
    }
    public void setTaxpayerTin(String taxpayerTin) {
        this.taxpayerTin = taxpayerTin;
    }
    public String getTaxType() {
        return taxType;
    }
    public void setTaxType(String taxType) {
        this.taxType = taxType;
    }
    public String getAccountStatus() {
        return accountStatus;
    }
    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    // displaying tax payer information
    public void displayTaxPayerInformation() {
        System.out.println("=================================");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Tax Payer TIN: " + taxpayerTin);
        System.out.println("Tax Payer Type: " + taxType);
        System.out.println("Account Status: " + accountStatus);
        System.out.println("=================================");
    }
}

