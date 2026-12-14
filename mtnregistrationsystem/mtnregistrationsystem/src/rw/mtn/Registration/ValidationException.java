package rw.mtn.Registration;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class ValidationException extends Exception {
    public ValidationException(String message){
        super(message);
    }

    private static String msg(int language, String rw, String en, String fr){
        switch (language) {
            case 1: return rw;
            case 3: return fr;
            default: return en;
        }
    }

    public static int validateRegistration(String input, ArrayList<MobileMoneyRegistration> list, int language) throws ValidationException{
        int id;
        try{
            id = Integer.parseInt(input.trim());
        }catch(NumberFormatException e){
            throw new ValidationException(msg(language, "Ikosa: Nomero yo kwiyandikisha igomba kuba umubare", "Error: Registration ID must be a number.", "Erreur: L'ID d'enregistrement doit etre un nombre."));
        }
        if(id<=0){
            throw new ValidationException(msg(language, "Ikosa: Nomero yo kwiyandikisha igomba kuba umubare.", "Error: Registration ID must be a positive number.", "Erreur: L'ID d'enregistrement doit etre un nombre positif."));
        }
        for(MobileMoneyRegistration r: list){
            if(r.getRegistrationId() == id){
                throw new ValidationException(msg(language, "Ikosa: Iyi nomero isanzwe yanditswe", "Error: Registration ID already exists.","Erreur: Cet ID d' enregistrement existe deja."));
            }

        }
        return id;
    }
    
    public static String validateName(String input, int language) throws ValidationException{
        if(input == null || input.trim().isEmpty()){
            throw new ValidationException(msg(language, "Ikosa Izina ntirigomba kuba ubusa.", "Error: Customer name must not be empty", "Erreur: Le nom du client ne doit pas etre vide."));
        }
        String name = input.trim();
        
        if(name.length()>20){
            throw new ValidationException(msg(language, "Ikosa: Izina ntirigomba kurenza inyuguti 20","Error: Customer name must not exceed 20 characters", "Erreur: Le nom ne doit pas depasser 20 caracteres."));
        }
        if(name.matches(".*\\d.*")){
            throw new ValidationException(msg(language, "Ikosa: Izina ntirigomba kugira imibare", "Error: Customer name must not contain digits", "Erreur: Le nom ne doit pas contenir de chiffres."));
        }
        return name;
    }

    public static String validateNationalId(String input, int language) throws ValidationException{
        if(input == null || !input.trim().matches("\\d{16}")){
            throw new ValidationException(msg(language,
                "Ikosa: Indangamuntu igomba kugira imibare 16 gusa.", "Error: National ID must contain exactly 16 digits","Erreur: La carte d' identite doit contenir exactement 16 chiffres."));
        }
        return input.trim();
    }

    public static String validatePhone(String input,
                                       ArrayList<MobileMoneyRegistration> list,
                                       int language) throws ValidationException {
        if (input == null || !input.trim().matches("\\d{10}")) {
            throw new ValidationException(msg(language,
                    "Ikosa: Nomero ya telefoni igomba kugira imibare 10. Ongera ugerageze.",
                    "Error: Phone number must contain exactly 10 digits. Please try again.",
                    "Erreur: Le numero doit contenir exactement 10 chiffres. Veuillez reessayer."));
        }
        String phone = input.trim();

        if (!(phone.startsWith("078") || phone.startsWith("079"))) {
            throw new ValidationException(msg(language,
                    "Ikosa: Nomero ya telefoni igomba gutangira na 078. Ongera ugerageze.",
                    "Error: Phone number must start with 078. Please try again.",
                    "Erreur: Le numero doit commencer par 078. Veuillez reessayer."));
        }

        for (MobileMoneyRegistration r : list) {
            if (r.getPhoneNumber().equals(phone)) {
                throw new ValidationException(msg(language,
                        "Ikosa: Iyi nomero ya telefoni isanzwe yanditswe.",
                        "Error: Phone number already registered.",
                        "Erreur: Ce numero est deja enregistre."));
            }
        }
        return phone;
    }

    public static String validateAddress(String input, int language) throws ValidationException {
        if (input == null || input.trim().isEmpty()) {
            throw new ValidationException(msg(language,
                    "Ikosa: Aderesi ntigomba kuba ubusa.",
                    "Error: Address must not be empty.",
                    "Erreur: L'adresse ne doit pas etre vide."));
        }
        return input.trim();
    }
        // RULE 6: Date of Birth must be dd/MM/yyyy and the customer must be 16 or older
    public static LocalDate validateDateOfBirth(String input, int language) throws ValidationException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        LocalDate dob;
        try {
            dob = LocalDate.parse(input.trim(), formatter);
        } catch (DateTimeParseException | NullPointerException e) {
            throw new ValidationException(msg(language,
                    "Ikosa: Andika itariki y'amavuko neza (dd/MM/yyyy).",
                    "Error: Enter a valid date of birth in the format dd/MM/yyyy.",
                    "Erreur: Entrez une date de naissance valide au format dd/MM/yyyy."));
        }

        int age = Period.between(dob, LocalDate.now()).getYears();
        if (age < 16) {
            throw new ValidationException(msg(language,
                    "Ikosa: Ugomba kuba urengeje imyaka 16 kugira ngo wiyandikishe.",
                    "Error: Only customers older than 16 years can register.",
                    "Erreur: Seuls les clients de plus de 16 ans peuvent s'inscrire."));
        }
        return dob;
    }

    public static String validateEmail(String input, int language) throws ValidationException {
        if (input == null || !input.trim().matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}")) {
            throw new ValidationException(msg(language,
                    "Ikosa: Imeyili yanditse nabi (urugero: john@example.com).",
                    "Error: Invalid email format (example: john@example.com).",
                    "Erreur: Format d'email invalide (exemple: john@example.com)."));
        }
        return input.trim();
    }
}
