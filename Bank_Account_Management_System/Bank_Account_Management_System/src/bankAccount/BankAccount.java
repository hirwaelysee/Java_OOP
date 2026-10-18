package bankAccount;

public class BankAccount {
    private int AccountNumber;
    private String Name;
    private int pin;
    private double balance;

    // creation of bank account constructor
    public BankAccount(int AccountNumber, String Name, int pin, double balance) {
        this.AccountNumber = AccountNumber;
        this.Name = Name;
        this.pin = pin;
        this.balance = balance;
    }

    //getters and setters for getAccountNumber
    public int getAccountNumber() {
        return this.AccountNumber;
    }
    public void setAccountNumber(int AccountNumber) {
        this.AccountNumber = AccountNumber;
    }

    // getters and setters for Name attribute
    public String getName() {
        return this.Name;
    }
    public void setName(String Name) {
        this.Name = Name;
    }

    // getters and setters for pin attribute
    public int getPin() {
        return this.pin;
    }
    public void setPin(int pin) {
        this.pin = pin;
    }

    //getters and setters for balance attribute
    public double getBalance() {
        return this.balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // method of checkingBalance
    public void checkingBalance(){
        System.out.println("The balance of the account is: "+ this.balance);
    }

    // withdrawing money method
    public void withdraw(double amount){
        this.balance -= amount;
        System.out.println("The balance of the account is: "+ this.balance+" and withdrawn money is "+ amount);
    }

    // depositing method
    public void deposit(double amount){
        this.balance += amount;
        System.out.println("You have deposited: "+ amount +" and the balance have been updated to: "+ this.balance);
    }

    // account information
    public void accountInformation(){
        System.out.println("===========================================");
        System.out.println("The account Number is: "+ this.AccountNumber);
        System.out.println("The account Name is: "+ this.Name);
        System.out.println("The account Balance is: "+ this.balance);
        System.out.println("===========================================");
    }

}
