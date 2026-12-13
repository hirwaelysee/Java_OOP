package rw.hospital.patient.services.finance.billing.calculation;

public class BillingCalculator {

    public BillingCalculator() {
    }

    public double calculateTotal(double consultationFee, double treatmentFee) {
        return consultationFee + treatmentFee;
    }

    public double calculateInsurance(double total, double coveragePercentage) {
        return total * toFraction(coveragePercentage);
    }

    public double calculatePayable(double total, double insuranceAmount) {
        return total - insuranceAmount;
    }

    double toFraction(double percentage) {
        return percentage / 100;
    }
}
