package rw.mtn.Registration;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static ArrayList<MobileMoneyRegistration> registrations =  new ArrayList<>();

    static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // remembers the last language chosen, used for the final list on Exit (English by default)
    static int lastLanguage = 2;

    public static void main(String[] args){
        RegistrationInterface welcome = new Customer();
        AbstractRegistration menu = new SimCard();

        boolean running = true;

        while(running){
            welcome.displayWelcome();
            menu.displayLanguageMenu();
            System.out.print("Select your preferred language: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                case "2":
                case "3":
                    lastLanguage = Integer.parseInt(choice);
                    registerCustomer(lastLanguage);
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Ikosa/ Error / Erreur: Hitamo 1-4 / Choose 1-4 / Choisissez 1-4.");
            }
        }

        displayAllRegistrations(lastLanguage);
        sc.close();
    }

    // picks the text in the selected language
    static String text(int language, String rw, String en, String fr) {
        switch (language) {
            case 1:  return rw;
            case 3:  return fr;
            default: return en;
        }
    }

    static void registerCustomer(int language) {
        String accepted = text(language, "Byemejwe neza.", "Accepted successfully.", "Accepte avec succes.");

        // 1. Registration ID
        int id;
        while (true) {
            System.out.print(text(language, "Andika nomero yo kwiyandikisha: ",
                    "Enter Registration ID: ", "Entrez l'ID d'enregistrement: "));
            try {
                id = ValidationException.validateRegistration(sc.nextLine(), registrations, language);
                System.out.println(accepted);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        // 2. Customer Name
        String name;
        while (true) {
            System.out.print(text(language, "Andika amazina y'umukiriya: ",
                    "Enter Customer Name: ", "Entrez le nom du client: "));
            try {
                name = ValidationException.validateName(sc.nextLine(), language);
                System.out.println(accepted);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        // 3. National ID
        String nationalId;
        while (true) {
            System.out.print(text(language, "Andika nomero y'indangamuntu: ",
                    "Enter National ID: ", "Entrez le numero de carte d'identite: "));
            try {
                nationalId = ValidationException.validateNationalId(sc.nextLine(), language);
                System.out.println(accepted);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        // 4. Phone Number
        String phone;
        while (true) {
            System.out.print(text(language, "Andika nomero ya telefoni: ",
                    "Enter Phone Number: ", "Entrez le numero de telephone: "));
            try {
                phone = ValidationException.validatePhone(sc.nextLine(), registrations, language);
                System.out.println(text(language, "Nomero ya telefoni yemejwe neza.",
                        "Phone number accepted successfully.", "Numero de telephone accepte avec succes."));
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        // 5. Address
        String address;
        while (true) {
            System.out.print(text(language, "Andika aderesi: ",
                    "Enter Address: ", "Entrez l'adresse: "));
            try {
                address = ValidationException.validateAddress(sc.nextLine(), language);
                System.out.println(accepted);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        // 6. Date of Birth
        LocalDate dob;
        while (true) {
            System.out.print(text(language, "Andika itariki y'amavuko (dd/MM/yyyy): ",
                    "Enter Date of Birth (dd/MM/yyyy): ", "Entrez la date de naissance (dd/MM/yyyy): "));
            try {
                dob = ValidationException.validateDateOfBirth(sc.nextLine(), language);
                System.out.println(accepted);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        // 7. Email
        String email;
        while (true) {
            System.out.print(text(language, "Andika imeyili: ",
                    "Enter Email Address: ", "Entrez l'adresse email: "));
            try {
                email = ValidationException.validateEmail(sc.nextLine(), language);
                System.out.println(accepted);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        // all fields valid: create objects (composition) and store them
        Customer customer = new Customer();
        SimCard simCard = new SimCard();
        MobileMoneyRegistration registration = new MobileMoneyRegistration(
                customer, simCard, id, name, nationalId, phone, address, dob, email);

        registrations.add(registration);

        customer.displayInformation(language);
        simCard.displaySimStatus(language);
        displayRegistration(registration, language);
        System.out.println(text(language, "Kwiyandikisha byagenze neza!",
                "Registration completed successfully!", "Enregistrement termine avec succes!"));
        System.out.println();
    }

    // prints one customer using string concatenation (section 7 of the exam)
    static void displayRegistration(MobileMoneyRegistration r, int language) {
        System.out.println(
                text(language, "Nomero yo kwiyandikisha: ", "Registration ID: ", "ID d'enregistrement: ") + r.getRegistrationId()
                + " | " + text(language, "Amazina: ", "Customer Name: ", "Nom du client: ") + r.getCustomerName()
                + " | " + text(language, "Indangamuntu: ", "National ID: ", "Carte d'identite: ") + r.getNationalId()
                + " | " + text(language, "Telefoni: ", "Phone Number: ", "Telephone: ") + r.getPhoneNumber()
                + " | " + text(language, "Aderesi: ", "Address: ", "Adresse: ") + r.getAddress()
                + " | " + text(language, "Itariki y'amavuko: ", "Date of Birth: ", "Date de naissance: ") + r.getDateOfBirth().format(DATE_FORMAT)
                + " | " + text(language, "Imeyili: ", "Email Address: ", "Adresse email: ") + r.getEmailAddress());
    }

    // before exiting: all customers (enhanced for loop) + total (size())
    static void displayAllRegistrations(int language) {
        System.out.println();
        System.out.println(text(language, "===== ABAKIRIYA BANDITSWE =====",
                "===== REGISTERED CUSTOMERS =====", "===== CLIENTS ENREGISTRES ====="));

        if (registrations.isEmpty()) {
            System.out.println(text(language, "Nta mukiriya wanditswe.",
                    "No customers registered.", "Aucun client enregistre."));
        }

        for (MobileMoneyRegistration r : registrations) {
            displayRegistration(r, language);
        }

        System.out.println(text(language, "Umubare w'abiyandikishije: ",
                "Total number of registrations: ", "Nombre total d'enregistrements: ") + registrations.size());
        System.out.println(text(language, "Murakoze!", "Thank you!", "Merci!"));
    }
}
