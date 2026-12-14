package rw.mtn.Registration;

abstract public class AbstractRegistration {
    public void displayLanguageMenu(){
        System.out.println("1. Kinyarwanda");
        System.out.println("2. English");
        System.out.println("3. French");
        System.out.println("4. Exit");
    }

    public abstract void displaySimStatus(int language);
}
