package rw.rra.vatreward.application.console;

import rw.rra.vatreward.common.exception.validation.ValidationException;
import rw.rra.vatreward.contracts.reward.RewardInterface;
import rw.rra.vatreward.domain.consumer.profile.Consumer;
import rw.rra.vatreward.domain.invoice.base.AbstractInvoice;
import rw.rra.vatreward.domain.invoice.ebm.EBMInvoice;
import rw.rra.vatreward.domain.registration.reward.VATRewardRegistration;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    static ArrayList<VATRewardRegistration> list = new ArrayList<>();

    static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    static int lastLanguage = 2;


    public static void main(String[] args){
        RewardInterface welcome = new Consumer();
        AbstractInvoice menu = new EBMInvoice();

        boolean running = true;

        while(running){
            welcome.displayWelcome();
            menu.displayLanguageMenu();
            System.out.println("Select Your Preferred Language Please");
            String choice = input.nextLine().trim();
            switch (choice){
                case "1":
                case "2":
                case "3":
                    lastLanguage=Integer.parseInt(choice);
                    registerCustomer(lastLanguage);
                    break;
                case "4":
                    running= false;
                    break;
                default:
                    System.out.println("Ikosa/ Error / Erreur: Hitamo 1-4 / Choose 1-4 / Choisissez 1-4.");
            }
        }
        displayAllRegistrations(lastLanguage);
        input.close();

    }

    static String text(int language, String rw, String en, String fr){
        switch (language){
            case 1: return rw;
            case 3: return fr;
            default: return en;
        }
    }

    static void registerCustomer(int language){
        String accepted = text(language,"Byemejwe neza.", "Accepted successfully.", "Accepte avec succes.");

        int rewardId;
        while(true){
            System.out.println(text(language, "Andika nomero yo kwiyandikisha", "Enter Registration ID", "Entrez l'ID d'enregistrement: "));

            try{
                rewardId = ValidationException.validateRewardId(input.nextLine(), list, language);
                System.out.println(accepted);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        String consumerName;
        while(true){
            System.out.println(text(language, "Andika amazina y'umukiriya: ",
                    "Enter Consumer Name Name: ", "Entrez le nom du client: "));

            try{
                consumerName = ValidationException.validateConsumerName(input.nextLine(), language);
                System.out.println(accepted);
                break;
            }catch (ValidationException e){
                System.out.println(e.getMessage());
            }
        }

        String nationalId;
        while(true){
            System.out.println(text(language, "Andika nomero y'indangamuntu: ",
                    "Enter National ID: ", "Entrez le numero de carte d'identite: "));

            try{
                nationalId = ValidationException.validateNationalId(input.nextLine(), language);
                System.out.println(accepted);
                break;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }

        String phoneNumber;
        while(true){
            System.out.println(text(language, "Andika nomero ya telefoni: ",
                    "Enter Phone Number: ", "Entrez le numero de telephone: "));

            try{
                phoneNumber = ValidationException.validatePhone(input.nextLine(), list, language);
                System.out.println(accepted);
                break;
            }catch (ValidationException e){
                System.out.println(e.getMessage());
            }
        }

        String invoiceNumber;
        while(true){
            System.out.println(text(language, "Andika Invoice Number yawe ",
                    "Enter Your invoice number ", "Entrez l' invoice number: "));

            try{
                invoiceNumber = ValidationException.validateInvoiceNumber(input.nextLine(), list, language);
                System.out.println(accepted);
                break;
            }catch (ValidationException e){
                System.out.println(e.getMessage());
            }
        }

        LocalDate invoiceDate;
        while(true){
            System.out.println(text(language, "Andika itariki y' wabonye invoice (dd/MM/yyyy): ",
                    "Enter Date of invoice (dd/MM/yyyy): ", "Entrez la date de invoice (dd/MM/yyyy): "));
            try{
                invoiceDate = ValidationException.validateInvoiceDate(input.nextLine(),language);
                System.out.println(accepted);
                break;
            }catch (ValidationException e){
                System.out.println(e.getMessage());
            }
        }

        double purchaseAmount;
        while(true){
            try{
                System.out.println(text(language, "Andika amafaranga wakiguze ",
                        "Enter the purchase amount ", "Entrez l' argentant que t' acheter: "));
                purchaseAmount = ValidationException.validatePurchaseAmount(input.nextLine(),language);
                System.out.println(accepted);
                break;
            }catch(ValidationException e){
                System.out.println(e.getMessage());
            }
        }

        Consumer consumer = new Consumer();
        EBMInvoice invoice = new EBMInvoice();

        VATRewardRegistration rewardRegister = new VATRewardRegistration(consumer,invoice,rewardId,consumerName,nationalId,phoneNumber,invoiceNumber,invoiceDate,purchaseAmount);
        list.add(rewardRegister);

        consumer.displayInformation(language);
        invoice.displayInvoiceStatus(language);
        displayRegistration(rewardRegister,language);

        System.out.println(text(language, "Kwiyandikisha byagenze neza!",
                "Registration completed successfully!", "Enregistrement termine avec succes!"));
    }

    static void displayRegistration(VATRewardRegistration list, int language){
        System.out.println(text(language, "Nomero yo kwiyandikisha: ", "Registration ID: ", "ID d'enregistrement: ") + list.getRewardId()
                + " | " + text(language, "Amazina: ", "Customer Name: ", "Nom du client: ") + list.getConsumerName()
                + " | " + text(language, "Indangamuntu: ", "National ID: ", "Carte d'identite: ") + list.getNationalId()
                + " | " + text(language, "Telefoni: ", "Phone Number: ", "Telephone: ") + list.getPhoneNumber()
                + " | " + text(language, "Umubare wa invoice: ", "Invoice Number ", "Invoice number ") + list.getInvoiceNumber()
                + " | " + text(language, "Itariki waboneyeho invoice: ", "Date you got the invoice: ", "Date de invoice: ") + list.getInvoiceDate().format(DATE_FORMAT)
                + " | " + text(language, "Amafaranga waguze igicuruzwa ", "Money you bought the product: ", "L' argent t' achete la produit ") + list.getPurchaseAmount());
    }

    static void displayAllRegistrations(int language) {
        System.out.println();
        System.out.println(text(language, "===== ABAKIRIYA BANDITSWE =====",
                "===== REGISTERED CUSTOMERS =====", "===== CLIENTS ENREGISTRES ====="));

        if (list.isEmpty()) {
            System.out.println(text(language, "Nta mukiriya wanditswe.",
                    "No consumer is registered.", "Aucun client enregistre."));
        }

        for (VATRewardRegistration r : list) {
            displayRegistration(r, language);
        }

        System.out.println(text(language, "Umubare w'abiyandikishije: ",
                "Total number of registrations: ", "Nombre total d'enregistrements: ") + list.size());
        System.out.println(text(language, "Murakoze!", "Thank you!", "Merci!"));
    }
}
