package rw.rra.vatreward.domain.consumer.profile;

import rw.rra.vatreward.contracts.reward.RewardInterface;

public class Consumer implements RewardInterface {
    @Override
    public void displayInformation(int language) {
        switch (language){
            case 1:
                System.out.println("Amakuru yumukiriya yemejwe");
                break;
            case 2:
                System.out.println("Customer information have been validated");
                break;
            case 3:
                System.out.println("Les informations du client ont ete validees.");
                break;
        }
    }
}
