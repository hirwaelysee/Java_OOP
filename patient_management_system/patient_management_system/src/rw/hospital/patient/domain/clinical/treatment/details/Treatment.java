package rw.hospital.patient.domain.clinical.treatment.details;

import java.text.DecimalFormat;

public class Treatment {

    private String treatmentCode;
    private double consultationFee;
    private double treatmentFee;

    public Treatment() {
    }

    public Treatment(String treatmentCode, double consultationFee, double treatmentFee) {
        this.treatmentCode = treatmentCode;
        this.consultationFee = consultationFee;
        this.treatmentFee = treatmentFee;
    }

    public String getTreatmentCode() {
        return treatmentCode;
    }

    public void setTreatmentCode(String treatmentCode) {
        this.treatmentCode = treatmentCode;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public double getTreatmentFee() {
        return treatmentFee;
    }

    public void setTreatmentFee(double treatmentFee) {
        this.treatmentFee = treatmentFee;
    }

    public void displayTreatmentInformation() {
        DecimalFormat money = new DecimalFormat("#,##0.##");
        System.out.println("Treatment Code: " + treatmentCode
                + " | Consultation Fee: " + money.format(consultationFee) + " RWF"
                + " | Treatment Fee: " + money.format(treatmentFee) + " RWF");
    }
}
