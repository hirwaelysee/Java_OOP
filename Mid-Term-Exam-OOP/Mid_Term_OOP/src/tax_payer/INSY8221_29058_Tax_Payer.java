package tax_payer;

public class INSY8221_29058_Tax_Payer {
    private String taxPayerTin;
    private String taxpayerName;
    private int taxpayerAge;
    private String taxpayerPhone;
    private String taxpayerEmail;

    public INSY8221_29058_Tax_Payer(String taxPayerTin, String taxpayerName, int taxpayerAge, String taxpayerPhone, String taxpayerEmail) {
        this.taxPayerTin = taxPayerTin;
        this.taxpayerName = taxpayerName;
        this.taxpayerAge = taxpayerAge;
        this.taxpayerPhone = taxpayerPhone;
        this.taxpayerEmail = taxpayerEmail;
    }

    // overloaded constructor
    public INSY8221_29058_Tax_Payer(String taxPayerTin, String taxpayerName, int taxpayerAge) {
        this(taxPayerTin, taxpayerName, taxpayerAge, "Not Provided", "Not Provided");
    }

    public String getTaxPayerTin() {
        return taxPayerTin;
    }
    public void setTaxPayerTin(String taxPayerTin) {
        this.taxPayerTin = taxPayerTin;
    }
    public String getTaxpayerName() {
        return taxpayerName;
    }
    public void setTaxpayerName(String taxpayerName) {
        this.taxpayerName = taxpayerName;
    }
    public int getTaxpayerAge() {
        return taxpayerAge;
    }
    public void setTaxpayerAge(int taxpayerAge) {
        this.taxpayerAge = taxpayerAge;
    }
    public String getTaxpayerPhone() {
        return taxpayerPhone;
    }
    public void setTaxpayerPhone(String taxpayerPhone) {
        this.taxpayerPhone = taxpayerPhone;
    }
    public String getTaxpayerEmail() {
        return taxpayerEmail;
    }
    public void setTaxpayerEmail(String taxpayerEmail) {
        this.taxpayerEmail = taxpayerEmail;
    }

    public void displayInformation() {
        System.out.println("================================");
        System.out.println("Tax Payer TIN: " + taxPayerTin);
        System.out.println("Tax Payer Name: " + taxpayerName);
        System.out.println("Tax Payer Age: " + taxpayerAge);
        System.out.println("Tax Payer Phone: " + taxpayerPhone);
        System.out.println("Tax Payer Email: " + taxpayerEmail);
        System.out.println("================================");
    }
}
