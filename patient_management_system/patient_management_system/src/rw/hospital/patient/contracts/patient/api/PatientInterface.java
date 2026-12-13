package rw.hospital.patient.contracts.patient.api;

public interface PatientInterface {

    default void displayWelcome() {
        System.out.println("Welcome to the Patient Registration System!");
    }

    void displayPatientInformation();
}
