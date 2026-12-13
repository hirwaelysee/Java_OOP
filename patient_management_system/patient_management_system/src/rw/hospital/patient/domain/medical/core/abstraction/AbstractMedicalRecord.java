package rw.hospital.patient.domain.medical.core.abstraction;

public abstract class AbstractMedicalRecord {

    protected void displayRecordHeader() {
        System.out.println("========== MEDICAL RECORD ==========");
    }
   
    public abstract void displayMedicalInformation();
}
