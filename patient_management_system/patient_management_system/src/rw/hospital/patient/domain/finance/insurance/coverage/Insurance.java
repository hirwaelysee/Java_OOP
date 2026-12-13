package rw.hospital.patient.domain.finance.insurance.coverage;

import java.text.DecimalFormat;

public class Insurance {

    private String insuranceType;
    private String policyNumber;
    private double coveragePercentage;

    public Insurance() {
    }

    public Insurance(String insuranceType, String policyNumber, double coveragePercentage) {
        this.insuranceType = insuranceType;
        this.policyNumber = policyNumber;
        this.coveragePercentage = coveragePercentage;
    }

    public String getInsuranceType() {
        return insuranceType;
    }

    public void setInsuranceType(String insuranceType) {
        this.insuranceType = insuranceType;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public double getCoveragePercentage() {
        return coveragePercentage;
    }

    public void setCoveragePercentage(double coveragePercentage) {
        this.coveragePercentage = coveragePercentage;
    }

    public void displayInsuranceInformation() {
        DecimalFormat percent = new DecimalFormat("0.##");
        System.out.println("Insurance Type: " + insuranceType
                + " | Policy Number: " + (policyNumber.isEmpty() ? "N/A" : policyNumber)
                + " | Coverage: " + percent.format(coveragePercentage) + "%");
    }
}
