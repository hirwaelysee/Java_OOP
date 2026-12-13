package rw.hospital.patient.domain.registration.patient.implementation;

import rw.hospital.patient.domain.clinical.treatment.details.Treatment;
import rw.hospital.patient.domain.finance.insurance.coverage.Insurance;
import rw.hospital.patient.domain.medical.record.implementation.MedicalRecord;
import rw.hospital.patient.domain.patient.identity.profile.Patient;
import rw.hospital.patient.domain.registration.aggregate.composition.CombinedPatient;
import rw.hospital.patient.domain.scheduling.appointment.details.Appointment;
import rw.hospital.patient.domain.staff.doctor.profile.Doctor;
import rw.hospital.patient.services.finance.billing.calculation.BillingCalculator;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PatientRegistration extends CombinedPatient {

    private int registrationId;
    private LocalDate registrationDate;
    private Doctor doctor;
    private Appointment appointment;
    private Treatment treatment;
    private Insurance insurance;

    public PatientRegistration() {
        super();
    }

    public PatientRegistration(Patient patient, MedicalRecord medicalRecord, int registrationId,
                               LocalDate registrationDate, Doctor doctor, Appointment appointment,
                               Treatment treatment, Insurance insurance) {
        super(patient, medicalRecord);
        this.registrationId = registrationId;
        this.registrationDate = registrationDate;
        this.doctor = doctor;
        this.appointment = appointment;
        this.treatment = treatment;
        this.insurance = insurance;
    }

    public int getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(int registrationId) {
        this.registrationId = registrationId;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
    }

    public Treatment getTreatment() {
        return treatment;
    }

    public void setTreatment(Treatment treatment) {
        this.treatment = treatment;
    }

    public Insurance getInsurance() {
        return insurance;
    }

    public void setInsurance(Insurance insurance) {
        this.insurance = insurance;
    }

    public void displayRegistration() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        DecimalFormat money = new DecimalFormat("#,##0.##");
        DecimalFormat percent = new DecimalFormat("0.##");

        BillingCalculator calculator = new BillingCalculator();
        double total = calculator.calculateTotal(treatment.getConsultationFee(), treatment.getTreatmentFee());
        double insuranceAmount = calculator.calculateInsurance(total, insurance.getCoveragePercentage());
        double payable = calculator.calculatePayable(total, insuranceAmount);

        String policyNumber = insurance.getPolicyNumber();
        if (policyNumber.isEmpty()) {
            policyNumber = "N/A";
        }

        String details = "Registration ID: " + registrationId
                + " | Registration Date: " + registrationDate.format(dateFormatter) + "\n"
                + "Patient ID: " + getPatient().getPatientId()
                + " | Patient Name: " + getPatient().getFullName()
                + " | National ID: " + getPatient().getNationalId()
                + " | Phone: " + getPatient().getPhoneNumber()
                + " | Date of Birth: " + getPatient().getDateOfBirth().format(dateFormatter) + "\n"
                + "Record Number: " + getMedicalRecord().getRecordNumber()
                + " | Diagnosis: " + getMedicalRecord().getDiagnosis() + "\n"
                + "Doctor ID: " + doctor.getDoctorId()
                + " | Doctor Name: " + doctor.getDoctorName()
                + " | Specialization: " + doctor.getSpecialization() + "\n"
                + "Appointment ID: " + appointment.getAppointmentId()
                + " | Date: " + appointment.getAppointmentDate().format(dateFormatter)
                + " | Time: " + appointment.getAppointmentTime().format(timeFormatter) + "\n"
                + "Treatment Code: " + treatment.getTreatmentCode()
                + " | Consultation Fee: " + money.format(treatment.getConsultationFee()) + " RWF"
                + " | Treatment Fee: " + money.format(treatment.getTreatmentFee()) + " RWF" + "\n"
                + "Insurance Type: " + insurance.getInsuranceType()
                + " | Policy Number: " + policyNumber
                + " | Coverage: " + percent.format(insurance.getCoveragePercentage()) + "%" + "\n"
                + "Total Bill: " + money.format(total) + " RWF"
                + " | Insurance Amount: " + money.format(insuranceAmount) + " RWF"
                + " | Patient Payable: " + money.format(payable) + " RWF";

        System.out.println(details);
    }
}
