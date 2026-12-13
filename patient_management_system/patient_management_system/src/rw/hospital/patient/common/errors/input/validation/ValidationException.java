package rw.hospital.patient.common.errors.input.validation;

import rw.hospital.patient.domain.registration.patient.implementation.PatientRegistration;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;

public class ValidationException extends Exception {

    private static String language = "EN";

    public ValidationException() {
        super();
    }

    public ValidationException(String message) {
        super(message);
    }

    public static void setLanguage(String selectedLanguage) {
        language = selectedLanguage;
    }

    private static String text(String kinyarwanda, String english, String french) {
        switch (language) {
            case "RW":
                return kinyarwanda;
            case "FR":
                return french;
            default:
                return english;
        }
    }

    private static void validateRequired(String value) throws ValidationException {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException(text(
                    "Iki gice ni itegeko, ntigishobora kuba ubusa.",
                    "This field is required and cannot be blank.",
                    "Ce champ est obligatoire et ne peut pas être vide."));
        }
    }

    public static void validatePositiveId(int id) throws ValidationException {
        if (id <= 0) {
            throw new ValidationException(text(
                    "ID igomba kuba umubare uri hejuru ya zeru.",
                    "ID must be a positive number greater than zero.",
                    "L'ID doit être un nombre positif supérieur à zéro."));
        }
    }

    public static void validateUniqueId(int id, ArrayList<PatientRegistration> records, boolean patientId)
            throws ValidationException {
        for (PatientRegistration registration : records) {
            if (patientId && registration.getPatient().getPatientId() == id) {
                throw new ValidationException(text(
                        "Iyi nimero y'umurwayi isanzwe yanditswe.",
                        "This patient ID already exists.",
                        "Cet ID de patient existe déjà."));
            }
            if (!patientId && registration.getRegistrationId() == id) {
                throw new ValidationException(text(
                        "Iyi nimero y'iyandikisha isanzwe ihari.",
                        "This registration ID already exists.",
                        "Cet ID d'enregistrement existe déjà."));
            }
        }
    }

    public static void validateName(String name) throws ValidationException {
        validateRequired(name);
        if (!name.matches("[A-Za-z ]{2,50}")) {
            throw new ValidationException(text(
                    "Izina rigomba kugira inyuguti n'imyanya gusa, kuva ku nyuguti 2 kugeza kuri 50.",
                    "Name must contain only letters and spaces (2-50 characters).",
                    "Le nom doit contenir uniquement des lettres et des espaces (2 à 50 caractères)."));
        }
    }

    public static void validateNationalId(String id, ArrayList<PatientRegistration> records)
            throws ValidationException {
        validateRequired(id);
        if (!id.matches("\\d{16}")) {
            throw new ValidationException(text(
                    "Indangamuntu igomba kugira imibare 16 gusa.",
                    "National ID must contain exactly 16 digits.",
                    "Le numéro d'identité doit contenir exactement 16 chiffres."));
        }
        for (PatientRegistration registration : records) {
            if (registration.getPatient().getNationalId().equals(id)) {
                throw new ValidationException(text(
                        "Iyi ndangamuntu isanzwe yanditswe.",
                        "This national ID is already registered.",
                        "Ce numéro d'identité est déjà enregistré."));
            }
        }
    }

    public static void validatePhone(String phone) throws ValidationException {
        validateRequired(phone);
        if (!phone.matches("07\\d{8}")) {
            throw new ValidationException(text(
                    "Telefone igomba kugira imibare 10 kandi igatangira na 07.",
                    "Phone number must have exactly 10 digits and start with 07.",
                    "Le numéro de téléphone doit contenir 10 chiffres et commencer par 07."));
        }
    }

    public static LocalDate parseDate(String input) throws ValidationException {
        validateRequired(input);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        try {
            return LocalDate.parse(input.trim(), formatter);
        } catch (DateTimeParseException e) {
            throw new ValidationException(text(
                    "Itariki ntiyemewe. Koresha dd/MM/yyyy (urugero: 15/06/1998).",
                    "Invalid date. Use dd/MM/yyyy (example: 15/06/1998).",
                    "Date invalide. Utilisez dd/MM/yyyy (exemple : 15/06/1998)."));
        }
    }

    public static LocalTime parseTime(String input) throws ValidationException {
        validateRequired(input);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm")
                .withResolverStyle(ResolverStyle.STRICT);
        try {
            return LocalTime.parse(input.trim(), formatter);
        } catch (DateTimeParseException e) {
            throw new ValidationException(text(
                    "Isaha ntiyemewe. Koresha HH:mm (urugero: 09:00).",
                    "Invalid time. Use HH:mm (example: 09:00).",
                    "Heure invalide. Utilisez HH:mm (exemple : 09:00)."));
        }
    }

    public static void validateBirthDate(LocalDate date) throws ValidationException {
        if (date == null) {
            throw new ValidationException(text(
                    "Itariki y'amavuko ntiyemewe.",
                    "Invalid date of birth.",
                    "Date de naissance invalide."));
        }
        if (date.isAfter(LocalDate.now())) {
            throw new ValidationException(text(
                    "Itariki y'amavuko ntishobora kuba mu gihe kizaza.",
                    "Date of birth cannot be in the future.",
                    "La date de naissance ne peut pas être dans le futur."));
        }
        int age = Period.between(date, LocalDate.now()).getYears();
        if (age < 18 || age > 120) {
            throw new ValidationException(text(
                    "Imyaka y'umurwayi igomba kuba hagati ya 18 na 120.",
                    "Patient age must be between 18 and 120 years.",
                    "L'âge du patient doit être compris entre 18 et 120 ans."));
        }
    }

    public static void validateRegistrationDate(LocalDate date) throws ValidationException {
        LocalDate today = LocalDate.now();
        if (date == null || !date.equals(today)) {
            String todayText = today.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            throw new ValidationException(text(
                    "Itariki y'iyandikisha igomba kuba iy'uyu munsi (" + todayText + ").",
                    "Registration date must be today's date (" + todayText + ").",
                    "La date d'enregistrement doit être la date du jour (" + todayText + ")."));
        }
    }

    public static void validateRecordNumber(String number, ArrayList<PatientRegistration> records)
            throws ValidationException {
        validateRequired(number);
        if (!number.matches("MR\\d{6}")) {
            throw new ValidationException(text(
                    "Nimero ya dosiye igomba kuba MR ikurikiwe n'imibare 6 (urugero: MR000001).",
                    "Record number must be MR followed by 6 digits (example: MR000001).",
                    "Le numéro du dossier doit être MR suivi de 6 chiffres (exemple : MR000001)."));
        }
        for (PatientRegistration registration : records) {
            if (registration.getMedicalRecord().getRecordNumber().equals(number)) {
                throw new ValidationException(text(
                        "Iyi nimero ya dosiye isanzwe ihari.",
                        "This record number already exists.",
                        "Ce numéro de dossier existe déjà."));
            }
        }
    }

    public static void validateDiagnosis(String diagnosis) throws ValidationException {
        validateRequired(diagnosis);
        int length = diagnosis.trim().length();
        if (length < 5 || length > 200) {
            throw new ValidationException(text(
                    "Isuzuma rigomba kugira inyuguti 5 kugeza kuri 200.",
                    "Diagnosis must contain 5 to 200 characters.",
                    "Le diagnostic doit contenir entre 5 et 200 caractères."));
        }
    }

    public static void validateDoctorId(String id) throws ValidationException {
        validateRequired(id);
        if (!id.matches("DR\\d{4}")) {
            throw new ValidationException(text(
                    "Nimero ya muganga igomba kuba DR ikurikiwe n'imibare 4 (urugero: DR0001).",
                    "Doctor ID must be DR followed by 4 digits (example: DR0001).",
                    "L'ID du médecin doit être DR suivi de 4 chiffres (exemple : DR0001)."));
        }
    }

    public static void validateSpecialization(String specialization) throws ValidationException {
        validateRequired(specialization);
        if (!specialization.equals("General") && !specialization.equals("Dental")
                && !specialization.equals("Pediatrics") && !specialization.equals("Surgery")) {
            throw new ValidationException(text(
                    "Ubuhanga bugomba kuba General, Dental, Pediatrics cyangwa Surgery.",
                    "Specialization must be General, Dental, Pediatrics or Surgery.",
                    "La spécialité doit être General, Dental, Pediatrics ou Surgery."));
        }
    }

    public static void validateDoctor(String id, String specialization) throws ValidationException {
        validateDoctorId(id);
        validateSpecialization(specialization);
    }

    public static void validateAppointmentId(String id, ArrayList<PatientRegistration> records)
            throws ValidationException {
        validateRequired(id);
        if (!id.matches("AP\\d{6}")) {
            throw new ValidationException(text(
                    "Nimero ya gahunda igomba kuba AP ikurikiwe n'imibare 6 (urugero: AP000001).",
                    "Appointment ID must be AP followed by 6 digits (example: AP000001).",
                    "L'ID du rendez-vous doit être AP suivi de 6 chiffres (exemple : AP000001)."));
        }
        for (PatientRegistration registration : records) {
            if (registration.getAppointment().getAppointmentId().equals(id)) {
                throw new ValidationException(text(
                        "Iyi nimero ya gahunda isanzwe ihari.",
                        "This appointment ID already exists.",
                        "Cet ID de rendez-vous existe déjà."));
            }
        }
    }

    public static void validateAppointmentDate(LocalDate date, LocalDate registrationDate)
            throws ValidationException {
        if (date == null || date.isBefore(registrationDate)) {
            throw new ValidationException(text(
                    "Itariki ya gahunda ntishobora kuba mbere y'itariki y'iyandikisha.",
                    "Appointment date cannot be before the registration date.",
                    "La date du rendez-vous ne peut pas être antérieure à la date d'enregistrement."));
        }
    }

    public static void validateAppointmentTime(LocalTime time) throws ValidationException {
        if (time == null || time.isBefore(LocalTime.of(8, 0)) || time.isAfter(LocalTime.of(17, 0))) {
            throw new ValidationException(text(
                    "Isaha ya gahunda igomba kuba hagati ya 08:00 na 17:00.",
                    "Appointment time must be between 08:00 and 17:00.",
                    "L'heure du rendez-vous doit être entre 08:00 et 17:00."));
        }
    }

    public static void validateAppointment(LocalDate date, LocalTime time, LocalDate registrationDate,
                                           String doctorId, ArrayList<PatientRegistration> records)
            throws ValidationException {
        validateAppointmentDate(date, registrationDate);
        validateAppointmentTime(time);
        for (PatientRegistration registration : records) {
            if (registration.getDoctor().getDoctorId().equals(doctorId)
                    && registration.getAppointment().getAppointmentDate().equals(date)
                    && registration.getAppointment().getAppointmentTime().equals(time)) {
                throw new ValidationException(text(
                        "Uyu muganga asanzwe afite gahunda kuri iyi tariki n'iyi saha.",
                        "This doctor already has an appointment at this date and time.",
                        "Ce médecin a déjà un rendez-vous à cette date et à cette heure."));
            }
        }
    }

    public static void validateTreatmentCode(String code) throws ValidationException {
        validateRequired(code);
        if (!code.matches("TR\\d{4}")) {
            throw new ValidationException(text(
                    "Kode y'ubuvuzi igomba kuba TR ikurikiwe n'imibare 4 (urugero: TR0001).",
                    "Treatment code must be TR followed by 4 digits (example: TR0001).",
                    "Le code du traitement doit être TR suivi de 4 chiffres (exemple : TR0001)."));
        }
    }

    public static void validateFees(double consultation, double treatment) throws ValidationException {
        if (!Double.isFinite(consultation) || consultation <= 0) {
            throw new ValidationException(text(
                    "Amafaranga yo kubonana na muganga agomba kuba umubare uri hejuru ya zeru.",
                    "Consultation fee must be a valid number greater than zero.",
                    "Les frais de consultation doivent être un nombre valide supérieur à zéro."));
        }
        if (!Double.isFinite(treatment) || treatment < 0) {
            throw new ValidationException(text(
                    "Amafaranga y'ubuvuzi agomba kuba umubare utari munsi ya zeru.",
                    "Treatment fee must be a valid number that is not negative.",
                    "Les frais de traitement doivent être un nombre valide non négatif."));
        }
    }

    public static void validateInsuranceType(String type) throws ValidationException {
        validateRequired(type);
        if (!type.equals("NONE") && !type.equals("PUBLIC") && !type.equals("PRIVATE")) {
            throw new ValidationException(text(
                    "Ubwoko bw'ubwishingizi bugomba kuba NONE, PUBLIC cyangwa PRIVATE.",
                    "Insurance type must be NONE, PUBLIC or PRIVATE.",
                    "Le type d'assurance doit être NONE, PUBLIC ou PRIVATE."));
        }
    }

    public static void validatePolicyNumber(String type, String policy) throws ValidationException {
        if (type.equals("NONE")) {
            if (policy != null && !policy.isEmpty()) {
                throw new ValidationException(text(
                        "Nimero y'amasezerano igomba kuba ubusa ku bwishingizi bwa NONE.",
                        "Policy number must be empty for insurance type NONE.",
                        "Le numéro de police doit être vide pour le type NONE."));
            }
            return;
        }
        validateRequired(policy);
        if (!policy.matches("[A-Za-z0-9]{6,20}")) {
            throw new ValidationException(text(
                    "Nimero y'amasezerano igomba kugira inyuguti cyangwa imibare 6 kugeza kuri 20.",
                    "Policy number must contain 6 to 20 letters or digits.",
                    "Le numéro de police doit contenir entre 6 et 20 lettres ou chiffres."));
        }
    }

    public static void validateCoverage(String type, double coverage) throws ValidationException {
        if (!Double.isFinite(coverage) || coverage < 0 || coverage > 100) {
            throw new ValidationException(text(
                    "Ijanisha ry'ubwishingizi rigomba kuba hagati ya 0 na 100.",
                    "Coverage percentage must be between 0 and 100.",
                    "Le pourcentage de couverture doit être compris entre 0 et 100."));
        }
        if (type.equals("NONE") && coverage != 0) {
            throw new ValidationException(text(
                    "Ijanisha rigomba kuba 0 ku bwishingizi bwa NONE.",
                    "Coverage must be 0 for insurance type NONE.",
                    "La couverture doit être 0 pour le type NONE."));
        }
        if (!type.equals("NONE") && coverage <= 0) {
            throw new ValidationException(text(
                    "Ijanisha rigomba kuba hejuru ya 0 ku murwayi ufite ubwishingizi.",
                    "Coverage must be greater than 0 for insured patients.",
                    "La couverture doit être supérieure à 0 pour les patients assurés."));
        }
    }

    public static void validateInsurance(String type, String policy, double coverage)
            throws ValidationException {
        validateInsuranceType(type);
        validatePolicyNumber(type, policy);
        validateCoverage(type, coverage);
    }

    public static int parseInteger(String input) throws ValidationException {
        validateRequired(input);
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new ValidationException(text(
                    "Injiza umubare wuzuye wemewe.",
                    "Please enter a valid whole number.",
                    "Veuillez entrer un nombre entier valide."));
        }
    }

    public static double parseAmount(String input) throws ValidationException {
        validateRequired(input);
        double amount;
        try {
            amount = Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            throw new ValidationException(text(
                    "Injiza umubare wemewe.",
                    "Please enter a valid number.",
                    "Veuillez entrer un nombre valide."));
        }
        if (!Double.isFinite(amount)) {
            throw new ValidationException(text(
                    "Injiza umubare wemewe.",
                    "Please enter a valid number.",
                    "Veuillez entrer un nombre valide."));
        }
        return amount;
    }

    public static void validateMenuChoice(int choice) throws ValidationException {
        if (choice < 1 || choice > 4) {
            throw new ValidationException(text(
                    "Hitamo umubare uri hagati ya 1 na 4.",
                    "Please choose a number between 1 and 4.",
                    "Veuillez choisir un nombre entre 1 et 4."));
        }
    }
}
