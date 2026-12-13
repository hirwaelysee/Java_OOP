package rw.hospital.patient.domain.patient.identity.profile;

import rw.hospital.patient.contracts.patient.api.PatientInterface;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Patient implements PatientInterface {


    private int patientId;
    private String fullName;
    private String nationalId;      
    private String phoneNumber;     
    private LocalDate dateOfBirth;

    
    public Patient() {
    }

    
    public Patient(int patientId, String fullName, String nationalId,
                   String phoneNumber, LocalDate dateOfBirth) {
        this.patientId = patientId;
        this.fullName = fullName;
        this.nationalId = nationalId;
        this.phoneNumber = phoneNumber;
        this.dateOfBirth = dateOfBirth;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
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

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    @Override
    public void displayPatientInformation() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Patient ID: " + patientId
                + " | Patient Name: " + fullName
                + " | National ID: " + nationalId
                + " | Phone: " + phoneNumber
                + " | Date of Birth: " + dateOfBirth.format(formatter));
    }

    public int calculateAge() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
}
