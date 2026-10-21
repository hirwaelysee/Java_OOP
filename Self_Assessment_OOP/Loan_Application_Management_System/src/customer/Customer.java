package customer;

public class Customer {
    private int customerId;
    private String customerName;
    private String customerEmail;
    private int customerAge;
    private double monthlyIncome;


    // first constructor to initialize all five attributes
    public Customer(int customerId, String customerName, String customerEmail, int customerAge, double monthlyIncome) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerAge = customerAge;
        this.monthlyIncome = monthlyIncome;
    }

    // constructor overloading to initialize customerid, customerName, customerAge
    public Customer(int customerId, String customerName, int customerAge){
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerAge = customerAge;
        this.customerEmail = "Not Provided";
        this.monthlyIncome = 0.0;
    }

    // getters and setters for customerId
    public int getCustomerId() {
        return customerId;
    }
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    // getters and setters for customerName
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    // getters and setters for customer Email
    public String getCustomerEmail() {
        return customerEmail;
    }
    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    // getters and setters for customer Age
    public int getCustomerAge() {
        return customerAge;
    }
    public void setCustomerAge(int customerAge) {
        this.customerAge = customerAge;
    }

    // getters and setters customer Monthly income
    public double getMonthlyIncome() {
        return monthlyIncome;
    }
    public void setMonthlyIncome(double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    // method to demonstrate customer information

    public void customerInformation(){
        System.out.println("===========================================");
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Customer Email: " + customerEmail);
        System.out.println("Customer Age: " + customerAge);
        System.out.println("Customer Monthly Income: " + monthlyIncome);
        System.out.println("===========================================");
    }
}
