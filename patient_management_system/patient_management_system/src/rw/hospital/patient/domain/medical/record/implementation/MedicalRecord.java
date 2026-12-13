package rw.hospital.patient.domain.medical.record.implementation;

import rw.hospital.patient.domain.medical.core.abstraction.AbstractMedicalRecord;

public class MedicalRecord extends AbstractMedicalRecord {

    private String recordNumber;
    private String diagnosis;

    public MedicalRecord() {
        super();
    }

    public MedicalRecord(String recordNumber, String diagnosis) {
        super();
        this.recordNumber = recordNumber;
        this.diagnosis = diagnosis;
    }

    public String getRecordNumber() {
        return recordNumber;
    }

    public void setRecordNumber(String recordNumber) {
        this.recordNumber = recordNumber;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    @Override
    public void displayMedicalInformation() {
        displayRecordHeader();
        System.out.println("Record Number: " + recordNumber
                + " | Diagnosis: " + diagnosis);
    }
}
