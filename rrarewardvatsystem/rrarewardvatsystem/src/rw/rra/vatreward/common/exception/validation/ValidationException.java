package rw.rra.vatreward.common.exception.validation;

import rw.rra.vatreward.domain.registration.reward.VATRewardRegistration;

import java.lang.classfile.constantpool.DoubleEntry;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;

public class ValidationException extends Exception{
    public ValidationException(String message){
        super(message);
    }

    private static String msg(int language, String rw, String en, String fr){
        switch (language){
            case 1:return rw;
            case 3: return fr;
            default: return en;
        }
    }

    public static int validateRewardId(String input, ArrayList<VATRewardRegistration> list, int language) throws ValidationException{
        int id;
        try {
            id= Integer.parseInt(input.trim());
        }catch(NumberFormatException e){
            throw new ValidationException(msg(language,
                    "Ikosa Nomero yo kwiyandikisha igomba kuba umubare",
                    "Error Registration id must be a number",
                    "Erreur id doit etre a numero"));
        }
        if(id<=0){
            throw new ValidationException(msg(language,
                    "Ikosa Nomero nago igomba kuba munsi ya zero",
                    "Error: The id should be above zero positive number",
                    "Erreur: id doit etre a nombre positif"));
        }
        for(VATRewardRegistration r: list){
            if(r.getRewardId() == id){
                throw new ValidationException(msg(language,
                        "Ikosa: Iyi nomero ifitwe nundi muntu",
                        "Error: The id is occupied by another person",
                        "Erreur: Le id existe deja"));
            }
        }
        return id;
    }

    public static String validateConsumerName(String input, int language) throws ValidationException{
        if(input == null || input.trim().isEmpty()){
            throw new ValidationException(msg(language,
                    "Ikosa ugomba gushyiramo izina",
                    "Error: name can not be left empty",
                    "Erreur: vous devais metre vons noms"));
        }
        String name = input.trim();
        if(name.length()>20){
            throw new ValidationException(msg(language,
                    "Ikosa: Izina ntirigomba kurenza inyuguti 20",
                    "Error: Customer name must not exceed 20 characters",
                    "Erreur: Le nom ne doit pas depasser 20 caracteres."));

        }
        if(name.matches(".*\\d.*")){
            throw new ValidationException(msg(language,
                    "Ikosa: Izina ntirigomba kugira imibare",
                    "Error: Customer name must not contain digits",
                    "Erreur: Le nom ne doit pas contenir de chiffres."));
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
                                       ArrayList<VATRewardRegistration> list,
                                       int language) throws ValidationException {
        if (input == null || !input.trim().matches("\\d{10}")) {
            throw new ValidationException(msg(language,
                    "Ikosa: Nomero ya telefoni igomba kugira imibare 10. Ongera ugerageze.",
                    "Error: Phone number must contain exactly 10 digits. Please try again.",
                    "Erreur: Le numero doit contenir exactement 10 chiffres. Veuillez reessayer."));
        }
        String phone = input.trim();

        if (!phone.startsWith("07")) {
            throw new ValidationException(msg(language,
                    "Ikosa: Nomero ya telefoni igomba gutangira na 078. Ongera ugerageze.",
                    "Error: Phone number must start with 078. Please try again.",
                    "Erreur: Le numero doit commencer par 078. Veuillez reessayer."));
        }

        for (VATRewardRegistration r : list) {
            if (r.getPhoneNumber().equals(phone)) {
                throw new ValidationException(msg(language,
                        "Ikosa: Iyi nomero ya telefoni isanzwe yanditswe.",
                        "Error: Phone number already registered.",
                        "Erreur: Ce numero est deja enregistre."));
            }
        }
        return phone;
    }

    public static String validateInvoiceNumber(String input, ArrayList<VATRewardRegistration> list,int language) throws ValidationException{
        if(input.isEmpty()){
            throw new ValidationException(msg(language,
                    "Ikosa: Shyiramo invoice yae",
                    "Error: Please put in the invoice number",
                    "Erreur: Vous devais mettre votre invoice number"));
        }
        String invoice = input.trim();

        for(VATRewardRegistration v: list){
            if(v.getInvoiceNumber().equals(invoice)){
                throw new ValidationException(msg(language,
                        "Ikosa: Iyi invoice number ifitwe nundi muntu",
                        "Error: Invoice number already owned by someone else",
                        "Erreur: Invoice est a une autre personne"));
            }
        }
        return invoice;
    }

    public static LocalDate validateInvoiceDate(String input, int language) throws ValidationException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        LocalDate invoiceDate;
        try {
            invoiceDate = LocalDate.parse(input.trim(), formatter);
        } catch (DateTimeParseException | NullPointerException e) {
            throw new ValidationException(msg(language,
                    "Ikosa: Andika itariki ya invoice neza (dd/MM/yyyy).",
                    "Error: Enter a valid date of invoice in the format dd/MM/yyyy.",
                    "Erreur: Entrez une date de invoice valide au format dd/MM/yyyy."));
        }

        int period = Period.between(invoiceDate, LocalDate.now()).getYears();
        if (period < 0) {
            throw new ValidationException(msg(language,
                    "Ikosa: Itariki ya invoice nago ibaho.",
                    "Error: Invoice Date is invalid.",
                    "Erreur: Le date the invoice ne pas valide."));
        }
        return invoiceDate;
    }

    public static Double validatePurchaseAmount(String input, int language) throws ValidationException{
        double amount = Double.parseDouble(input.trim());
        if(amount <0){
            throw new ValidationException(msg(language,
                    "Ikosa: ibyo waguze nago bishobora kujya munsi ya zero",
                    "Error: Purchase amount can not be zero",
                    "Erreur: Purchase amount ne peut pas etre en negatif"));
        }
        return amount;
    }
}
