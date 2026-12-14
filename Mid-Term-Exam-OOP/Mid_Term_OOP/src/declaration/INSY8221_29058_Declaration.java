package declaration;

public class INSY8221_29058_Declaration {
    private String declarationId;
    private String accountNumber;
    private double taxableAmount;
    private double declaredTax;

    public INSY8221_29058_Declaration(String declarationId, String accountNumber, double taxableAmount, double declaredTax) {
        this.declarationId = declarationId;
        this.accountNumber = accountNumber;
        this.taxableAmount = taxableAmount;
        this.declaredTax = declaredTax;
    }

    public String getDeclarationId() {
        return declarationId;
    }
    public void setDeclarationId(String declarationId) {
        this.declarationId = declarationId;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    public double getTaxableAmount() {
        return taxableAmount;
    }
    public void setTaxableAmount(double taxableAmount) {
        this.taxableAmount = taxableAmount;
    }
    public double getDeclaredTax() {
        return declaredTax;
    }
    public void setDeclaredTax(double declaredTax) {
        this.declaredTax = declaredTax;
    }

    // displaying declaration information
    public void displayDeclarationInformation(){
        System.out.println("==================================");
        System.out.println("Declaration ID: " + declarationId);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Taxable Amount: " + taxableAmount);
        System.out.println("Declared Tax: " + declaredTax);
        System.out.println("==================================");
    }

    // for standard vat
    public double calculateTax(double amount){
        return amount * 0.18;
    }

    // overloading the calculate tax
    // used for other tax types such as PAYE and Income tax
    public double calculateTax(double amount, double rate){
        return amount * rate;
    }

}
