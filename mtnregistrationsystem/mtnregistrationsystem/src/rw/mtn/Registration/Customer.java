package rw.mtn.Registration;

public class Customer implements RegistrationInterface{

    public Customer(){}

    @Override
    public void displayInformation(int language) {
        switch (language) {
            case 1:
                System.out.println("Amakuru y' umukiriya yemejwe.");
                break;
            case 2:
                System.out.println("Customer information has been validated");
                break;
            case 3:
                System.out.println("Les informations du client ont ete validees.");
                break;
        }    
    }
}
