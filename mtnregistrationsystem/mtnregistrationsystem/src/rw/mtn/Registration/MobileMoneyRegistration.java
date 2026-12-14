package rw.mtn.Registration;

import java.time.LocalDate;

public class MobileMoneyRegistration extends CombinedRegistration{
    private int registrationId;
    private String customerName;
    private String nationalId;
    private String phoneNumber;
    private String address;
    private LocalDate dateOfBirth;
    private String emailAddress;

    public MobileMoneyRegistration(Customer customer, SimCard simCard, int registrationId, String customerName, String nationalId, String phoneNumber, String address, LocalDate dateOfBirth, String emailAddress) {
        super(customer, simCard);
        this.registrationId = registrationId;
        this.customerName = customerName;
        this.nationalId = nationalId;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.dateOfBirth = dateOfBirth;
        this.emailAddress = emailAddress;
    }

    public MobileMoneyRegistration(){}

    public int getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(int registrationId) {
        this.registrationId = registrationId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }
}
