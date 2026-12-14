package rw.mtn.Registration;

public interface RegistrationInterface {
    default void displayWelcome(){
        System.out.println("MTN MOBILE MONEY - SIM CARD REGISTRATION SYSTEM");
    }
    void displayInformation(int language);
}
