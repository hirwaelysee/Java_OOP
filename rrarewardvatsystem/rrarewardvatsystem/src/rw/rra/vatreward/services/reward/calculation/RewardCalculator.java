package rw.rra.vatreward.services.reward.calculation;

public class RewardCalculator {
    public static double calculateVAT(double amount){
        return amount*0.18;
    }
    public static double calculateReward(double vat){
        return vat*0.10;
    }
}
