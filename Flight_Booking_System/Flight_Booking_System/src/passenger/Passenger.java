package passenger;

public class Passenger {
    private int passengerId;
    private String passengerName;
    private String passengerEmail;
    private int passengerAge;
    private String passportNumber;

    public Passenger(int passengerId, String passengerName, String passengerEmail, int passengerAge, String passportNumber) {
        this.passengerId = passengerId;
        this.passengerName = passengerName;
        this.passengerEmail = passengerEmail;
        this.passengerAge = passengerAge;
        this.passportNumber = passportNumber;
    }

    public int getPassengerId() {
        return passengerId;
    }
    public void setPassengerId(int passengerId) {
        this.passengerId = passengerId;
    }

    public String getPassengerName() {
        return passengerName;
    }
    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getPassengerEmail() {
        return passengerEmail;
    }
    public void setPassengerEmail(String passengerEmail) {
        this.passengerEmail = passengerEmail;
    }
    public int getPassengerAge() {
        return passengerAge;
    }
    public void setPassengerAge(int passengerAge) {
        this.passengerAge = passengerAge;
    }

    public String getPassportNumber() {
        return passportNumber;
    }
    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    @Override
    public String toString() {
        return this.passengerId + " " + this.passengerName + " " + " " +this.passengerEmail + " " + this.passengerAge + " " + this.passportNumber;
    }
}
