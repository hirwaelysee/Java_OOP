package rw.hospital.patient.domain.registration.aggregate.composition;

import rw.hospital.patient.domain.medical.record.implementation.MedicalRecord;
import rw.hospital.patient.domain.patient.identity.profile.Patient;

public class CombinedPatient {

    private Patient patient;
    private MedicalRecord medicalRecord;

    public CombinedPatient() {
    }

    public CombinedPatient(Patient patient, MedicalRecord medicalRecord) {
        this.patient = patient;
        this.medicalRecord = medicalRecord;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public MedicalRecord getMedicalRecord() {
        return medicalRecord;
    }

    public void setMedicalRecord(MedicalRecord medicalRecord) {
        this.medicalRecord = medicalRecord;
    }

    public void displayCombinedInformation() {
        patient.displayPatientInformation();
        medicalRecord.displayMedicalInformation();
    }
}
