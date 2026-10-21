package guarantor;

public class Guarantor {
    private int guarantorId;
    private String guarantorName;
    private String guarantorEmail;
    private String guarantorPhone;
    private double monthlyIncome;


    public Guarantor(int guarantorId, String guarantorName, String guarantorEmail, String guarantorPhone, double monthlyIncome ) {
        this.guarantorId = guarantorId;
        this.guarantorName = guarantorName;
        this.guarantorEmail = guarantorEmail;
        this.guarantorPhone = guarantorPhone;
        this.monthlyIncome = monthlyIncome;
    }

    // setters and getters for guarantor Id
    public int getGuarantorId() {
        return guarantorId;
    }
    public void setGuarantorId(int guarantorId) {
        this.guarantorId = guarantorId;
    }
    // setters and getters for guarantorName
    public String getGuarantorName() {
        return guarantorName;
    }
    public void setGuarantorName(String guarantorName) {
        this.guarantorName = guarantorName;
    }
    // setters and getters for guarantor email
    public String getGuarantorEmail() {
        return guarantorEmail;
    }
    public void setGuarantorEmail(String guarantorEmail) {
        this.guarantorEmail = guarantorEmail;
    }

    // setters and getters for guarantorPhone
    public String getGuarantorPhone() {
        return guarantorPhone;
    }
    public void setGuarantorPhone(String guarantorPhone) {
        this.guarantorPhone = guarantorPhone;
    }

    // setters and getters for monthlyIncome
    public double getMonthlyIncome() {
        return monthlyIncome;
    }
    public void setMonthlyIncome(double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    // information for the guarantor
    public void guarantorInformation(){
        System.out.println("=====================================");
        System.out.println("Guarantor Id: " + guarantorId);
        System.out.println("Guarantor Name: " + guarantorName);
        System.out.println("Guarantor Email: " + guarantorEmail);
        System.out.println("Guarantor Phone: " + guarantorPhone);
        System.out.println("Monthly Income: " + monthlyIncome);
        System.out.println("=====================================");
    }
}
