package rw.rra.vatreward.application.console;

import rw.rra.vatreward.contracts.reward.RewardInterface;
import rw.rra.vatreward.domain.consumer.profile.Consumer;
import rw.rra.vatreward.domain.invoice.base.AbstractInvoice;
import rw.rra.vatreward.domain.invoice.ebm.EBMInvoice;
import rw.rra.vatreward.domain.registration.reward.VATRewardRegistration;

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
            System.out.println("Select Your Prefered Language Please");
            String choice = input.nextLine().trim();
        }
    }

}
