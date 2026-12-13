package rw.hospital.patient.application.presentation.console.entrypoint;

import rw.hospital.patient.common.errors.input.validation.ValidationException;
import rw.hospital.patient.contracts.patient.api.PatientInterface;
import rw.hospital.patient.domain.clinical.treatment.details.Treatment;
import rw.hospital.patient.domain.finance.insurance.coverage.Insurance;
import rw.hospital.patient.domain.medical.core.abstraction.AbstractMedicalRecord;
import rw.hospital.patient.domain.medical.record.implementation.MedicalRecord;
import rw.hospital.patient.domain.patient.identity.profile.Patient;
import rw.hospital.patient.domain.registration.patient.implementation.PatientRegistration;
import rw.hospital.patient.domain.scheduling.appointment.details.Appointment;
import rw.hospital.patient.domain.staff.doctor.profile.Doctor;
import rw.hospital.patient.services.finance.billing.calculation.BillingCalculator;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<PatientRegistration> records = new ArrayList<>();
        boolean running = true;

        try {
            while (running) {
                displayMenu();
                String input = scanner.nextLine();
                int choice;
                ValidationException.setLanguage("EN");
                try {
                    choice = ValidationException.parseInteger(input);
                    ValidationException.validateMenuChoice(choice);
                } catch (ValidationException e) {
                    System.out.println("Error: " + e.getMessage());
                    continue;
                }

                PatientRegistration registration;
                switch (choice) {
                    case 1:
                        registration = registerPatient(scanner, records, "RW");
                        records.add(registration);
                        break;
                    case 2:
                        registration = registerPatient(scanner, records, "EN");
                        records.add(registration);
                        break;
                    case 3:
                        registration = registerPatient(scanner, records, "FR");
                        records.add(registration);
                        break;
                    case 4:
                        running = false;
                        break;
                    default:
                        System.out.println("Error: Please choose a number between 1 and 4.");
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println();
            System.out.println("No more input. Closing the application.");
        }

        displayAllRegistrations(records);
        displaySummary(records);
        System.out.println("Thank you for using the Patient Management System. Goodbye!");
        scanner.close();
    }

    public static void displayMenu() {
        System.out.println();
        System.out.println("PATIENT MANAGEMENT SYSTEM");
        System.out.println("1. Kinyarwanda");
        System.out.println("2. English");
        System.out.println("3. French");
        System.out.println("4. Exit");
        System.out.print("Select your preferred language: ");
    }

    public static PatientRegistration registerPatient(Scanner scanner, ArrayList<PatientRegistration> records,
                                                      String language) {
        ValidationException.setLanguage(language);

        System.out.println();
        System.out.println(text(language,
                "========== KWANDIKISHA UMURWAYI ==========",
                "========== PATIENT REGISTRATION ==========",
                "========== ENREGISTREMENT DU PATIENT =========="));
        PatientInterface welcome = new Patient();
        welcome.displayWelcome();

        int registrationId = 0;
        while (true) {
            try {
                String input = ask(scanner, text(language,
                        "Injiza nimero y'iyandikisha: ",
                        "Enter registration ID: ",
                        "Entrez l'ID d'enregistrement : "));
                registrationId = ValidationException.parseInteger(input);
                ValidationException.validatePositiveId(registrationId);
                ValidationException.validateUniqueId(registrationId, records, false);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        LocalDate registrationDate = null;
        while (true) {
            try {
                String input = ask(scanner, text(language,
                        "Injiza itariki y'iyandikisha (dd/MM/yyyy): ",
                        "Enter registration date (dd/MM/yyyy): ",
                        "Entrez la date d'enregistrement (dd/MM/yyyy) : "));
                registrationDate = ValidationException.parseDate(input);
                ValidationException.validateRegistrationDate(registrationDate);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        int patientId = 0;
        while (true) {
            try {
                String input = ask(scanner, text(language,
                        "Injiza nimero y'umurwayi: ",
                        "Enter patient ID: ",
                        "Entrez l'ID du patient : "));
                patientId = ValidationException.parseInteger(input);
                ValidationException.validatePositiveId(patientId);
                ValidationException.validateUniqueId(patientId, records, true);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        String fullName = "";
        while (true) {
            try {
                fullName = ask(scanner, text(language,
                        "Injiza amazina y'umurwayi: ",
                        "Enter patient full name: ",
                        "Entrez le nom complet du patient : "));
                ValidationException.validateName(fullName);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        String nationalId = "";
        while (true) {
            try {
                nationalId = ask(scanner, text(language,
                        "Injiza nimero y'indangamuntu (imibare 16): ",
                        "Enter national ID (16 digits): ",
                        "Entrez le numéro d'identité nationale (16 chiffres) : "));
                ValidationException.validateNationalId(nationalId, records);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        String phoneNumber = "";
        while (true) {
            try {
                phoneNumber = ask(scanner, text(language,
                        "Injiza nimero ya telefone (07XXXXXXXX): ",
                        "Enter phone number (07XXXXXXXX): ",
                        "Entrez le numéro de téléphone (07XXXXXXXX) : "));
                ValidationException.validatePhone(phoneNumber);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        LocalDate dateOfBirth = null;
        while (true) {
            try {
                String input = ask(scanner, text(language,
                        "Injiza itariki y'amavuko (dd/MM/yyyy): ",
                        "Enter date of birth (dd/MM/yyyy): ",
                        "Entrez la date de naissance (dd/MM/yyyy) : "));
                dateOfBirth = ValidationException.parseDate(input);
                ValidationException.validateBirthDate(dateOfBirth);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        String recordNumber = "";
        while (true) {
            try {
                recordNumber = ask(scanner, text(language,
                        "Injiza nimero ya dosiye (urugero: MR000001): ",
                        "Enter record number (example: MR000001): ",
                        "Entrez le numéro du dossier (exemple : MR000001) : "));
                ValidationException.validateRecordNumber(recordNumber, records);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        String diagnosis = "";
        while (true) {
            try {
                diagnosis = ask(scanner, text(language,
                        "Injiza isuzuma (diagnosis): ",
                        "Enter diagnosis: ",
                        "Entrez le diagnostic : "));
                ValidationException.validateDiagnosis(diagnosis);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        String doctorId = "";
        while (true) {
            try {
                doctorId = ask(scanner, text(language,
                        "Injiza nimero ya muganga (urugero: DR0001): ",
                        "Enter doctor ID (example: DR0001): ",
                        "Entrez l'ID du médecin (exemple : DR0001) : "));
                ValidationException.validateDoctorId(doctorId);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        String doctorName = "";
        while (true) {
            try {
                doctorName = ask(scanner, text(language,
                        "Injiza amazina ya muganga: ",
                        "Enter doctor name: ",
                        "Entrez le nom du médecin : "));
                ValidationException.validateName(doctorName);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        String specialization = "";
        while (true) {
            try {
                specialization = ask(scanner, text(language,
                        "Injiza ubuhanga bwa muganga (General, Dental, Pediatrics, Surgery): ",
                        "Enter specialization (General, Dental, Pediatrics, Surgery): ",
                        "Entrez la spécialité (General, Dental, Pediatrics, Surgery) : "));
                ValidationException.validateDoctor(doctorId, specialization);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        String appointmentId = "";
        while (true) {
            try {
                appointmentId = ask(scanner, text(language,
                        "Injiza nimero ya gahunda (urugero: AP000001): ",
                        "Enter appointment ID (example: AP000001): ",
                        "Entrez l'ID du rendez-vous (exemple : AP000001) : "));
                ValidationException.validateAppointmentId(appointmentId, records);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        LocalDate appointmentDate = null;
        while (true) {
            try {
                String input = ask(scanner, text(language,
                        "Injiza itariki ya gahunda (dd/MM/yyyy): ",
                        "Enter appointment date (dd/MM/yyyy): ",
                        "Entrez la date du rendez-vous (dd/MM/yyyy) : "));
                appointmentDate = ValidationException.parseDate(input);
                ValidationException.validateAppointmentDate(appointmentDate, registrationDate);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        LocalTime appointmentTime = null;
        while (true) {
            try {
                String input = ask(scanner, text(language,
                        "Injiza isaha ya gahunda (HH:mm, 08:00 - 17:00): ",
                        "Enter appointment time (HH:mm, 08:00 - 17:00): ",
                        "Entrez l'heure du rendez-vous (HH:mm, 08:00 - 17:00) : "));
                appointmentTime = ValidationException.parseTime(input);
                ValidationException.validateAppointment(appointmentDate, appointmentTime,
                        registrationDate, doctorId, records);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        String treatmentCode = "";
        while (true) {
            try {
                treatmentCode = ask(scanner, text(language,
                        "Injiza kode y'ubuvuzi (urugero: TR0001): ",
                        "Enter treatment code (example: TR0001): ",
                        "Entrez le code du traitement (exemple : TR0001) : "));
                ValidationException.validateTreatmentCode(treatmentCode);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        double consultationFee = 0;
        while (true) {
            try {
                String input = ask(scanner, text(language,
                        "Injiza amafaranga yo kubonana na muganga (RWF): ",
                        "Enter consultation fee (RWF): ",
                        "Entrez les frais de consultation (RWF) : "));
                consultationFee = ValidationException.parseAmount(input);
                ValidationException.validateFees(consultationFee, 0);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        double treatmentFee = 0;
        while (true) {
            try {
                String input = ask(scanner, text(language,
                        "Injiza amafaranga y'ubuvuzi (RWF): ",
                        "Enter treatment fee (RWF): ",
                        "Entrez les frais de traitement (RWF) : "));
                treatmentFee = ValidationException.parseAmount(input);
                ValidationException.validateFees(consultationFee, treatmentFee);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        String insuranceType = "";
        while (true) {
            try {
                insuranceType = ask(scanner, text(language,
                        "Injiza ubwoko bw'ubwishingizi (NONE, PUBLIC, PRIVATE): ",
                        "Enter insurance type (NONE, PUBLIC, PRIVATE): ",
                        "Entrez le type d'assurance (NONE, PUBLIC, PRIVATE) : "));
                ValidationException.validateInsuranceType(insuranceType);
                break;
            } catch (ValidationException e) {
                showError(language, e);
            }
        }

        String policyNumber = "";
        double coveragePercentage = 0;
        if (insuranceType.equals("NONE")) {
            System.out.println(text(language,
                    "Nta bwishingizi: nimero y'amasezerano ni ubusa, ijanisha ni 0%.",
                    "No insurance: policy number is empty and coverage is 0%.",
                    "Pas d'assurance : le numéro de police est vide et la couverture est de 0 %."));
        } else {
            while (true) {
                try {
                    policyNumber = ask(scanner, text(language,
                            "Injiza nimero y'amasezerano y'ubwishingizi (inyuguti/imibare 6-20): ",
                            "Enter policy number (6-20 letters/digits): ",
                            "Entrez le numéro de police (6-20 lettres/chiffres) : "));
                    ValidationException.validatePolicyNumber(insuranceType, policyNumber);
                    break;
                } catch (ValidationException e) {
                    showError(language, e);
                }
            }

            while (true) {
                try {
                    String input = ask(scanner, text(language,
                            "Injiza ijanisha ry'ubwishingizi (1-100): ",
                            "Enter coverage percentage (1-100): ",
                            "Entrez le pourcentage de couverture (1-100) : "));
                    coveragePercentage = ValidationException.parseAmount(input);
                    ValidationException.validateInsurance(insuranceType, policyNumber, coveragePercentage);
                    break;
                } catch (ValidationException e) {
                    showError(language, e);
                }
            }
        }

        Patient patient = new Patient(patientId, fullName, nationalId, phoneNumber, dateOfBirth);
        MedicalRecord medicalRecord = new MedicalRecord(recordNumber, diagnosis);
        Doctor doctor = new Doctor(doctorId, doctorName, specialization);
        Appointment appointment = new Appointment(appointmentId, appointmentDate, appointmentTime);
        Treatment treatment = new Treatment(treatmentCode, consultationFee, treatmentFee);
        Insurance insurance = new Insurance(insuranceType, policyNumber, coveragePercentage);

        PatientRegistration registration = new PatientRegistration(patient, medicalRecord, registrationId,
                registrationDate, doctor, appointment, treatment, insurance);

        System.out.println();
        System.out.println(text(language,
                "---------- Umwirondoro w'umurwayi ----------",
                "---------- Patient profile ----------",
                "---------- Profil du patient ----------"));
        PatientInterface patientReference = patient;
        patientReference.displayPatientInformation();
        AbstractMedicalRecord recordReference = medicalRecord;
        recordReference.displayMedicalInformation();
        System.out.println(text(language,
                "Imyaka y'umurwayi: " + patient.calculateAge(),
                "Patient age: " + patient.calculateAge(),
                "Âge du patient : " + patient.calculateAge()));

        BillingCalculator calculator = new BillingCalculator();
        double total = calculator.calculateTotal(consultationFee, treatmentFee);
        double insuranceAmount = calculator.calculateInsurance(total, coveragePercentage);
        double payable = calculator.calculatePayable(total, insuranceAmount);
        DecimalFormat money = new DecimalFormat("#,##0.##");
        System.out.println(text(language,
                "Umurwayi azishyura: " + money.format(payable) + " RWF",
                "Patient will pay: " + money.format(payable) + " RWF",
                "Le patient paiera : " + money.format(payable) + " RWF"));

        System.out.println();
        System.out.println(text(language,
                "---------- Incamake y'iyandikisha ----------",
                "---------- Registration details ----------",
                "---------- Détails de l'enregistrement ----------"));
        registration.displayRegistration();
        System.out.println();
        System.out.println(text(language,
                "Kwandikisha umurwayi byagenze neza!",
                "Patient registration completed successfully!",
                "Enregistrement du patient effectué avec succès !"));

        return registration;
    }

    public static void displayAllRegistrations(ArrayList<PatientRegistration> records) {
        System.out.println();
        System.out.println("========== ALL REGISTRATIONS ==========");
        if (records.size() == 0) {
            System.out.println("No registrations were recorded.");
            return;
        }
        int number = 1;
        for (PatientRegistration registration : records) {
            System.out.println("----- Registration " + number + " -----");
            registration.displayRegistration();
            number++;
        }
    }

    public static void displaySummary(ArrayList<PatientRegistration> records) {
        BillingCalculator calculator = new BillingCalculator();
        double totalBilled = 0;
        double totalInsurance = 0;
        double totalPayable = 0;

        for (PatientRegistration registration : records) {
            double total = calculator.calculateTotal(registration.getTreatment().getConsultationFee(),
                    registration.getTreatment().getTreatmentFee());
            double insuranceAmount = calculator.calculateInsurance(total,
                    registration.getInsurance().getCoveragePercentage());
            double payable = calculator.calculatePayable(total, insuranceAmount);

            totalBilled = totalBilled + total;
            totalInsurance = totalInsurance + insuranceAmount;
            totalPayable = totalPayable + payable;
        }

        DecimalFormat money = new DecimalFormat("#,##0.##");
        System.out.println();
        System.out.println("========== SUMMARY ==========");
        System.out.println("Total Patients: " + records.size());
        System.out.println("Total Billed Amount: " + money.format(totalBilled) + " RWF");
        System.out.println("Total Insurance Amount: " + money.format(totalInsurance) + " RWF");
        System.out.println("Total Patient Payable: " + money.format(totalPayable) + " RWF");
    }

    private static String ask(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static void showError(String language, ValidationException e) {
        System.out.println(text(language, "Ikosa: ", "Error: ", "Erreur : ") + e.getMessage());
    }

    private static String text(String language, String kinyarwanda, String english, String french) {
        switch (language) {
            case "RW":
                return kinyarwanda;
            case "FR":
                return french;
            default:
                return english;
        }
    }
}
