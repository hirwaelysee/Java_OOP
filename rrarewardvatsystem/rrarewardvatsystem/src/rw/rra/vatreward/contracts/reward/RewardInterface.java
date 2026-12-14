package rw.rra.vatreward.contracts.reward;

public interface RewardInterface {
    default void displayWelcome(){
        System.out.println("Welcome to RRA VAT Reward Management System");
    }
    void displayInformation(int language);
}
