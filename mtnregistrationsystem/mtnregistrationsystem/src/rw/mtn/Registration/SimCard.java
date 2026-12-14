package rw.mtn.Registration;

public class SimCard extends AbstractRegistration{

    public SimCard(){}

    @Override
    public void displaySimStatus(int language) {
       switch (language) {
        case 1:
            System.out.println("SIM kadi yawe yanditswe neza.");
            break;
        case 2:
            System.out.println("Your SIM card has been registered successfully");
            break;
        case 3:
            System.out.println("Votre carte SIM a ete enregistree avec succes.");
            break;
       }
    }
}
