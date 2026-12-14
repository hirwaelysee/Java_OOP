package rw.mtn.Registration;

public class CombinedRegistration {
    private Customer customer;
    private SimCard simCard;

    public CombinedRegistration(Customer customer, SimCard simCard) {
        this.customer = customer;
        this.simCard = simCard;
    }

    public CombinedRegistration(){}
    
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public SimCard getSimCard() {
        return simCard;
    }

    public void setSimCard(SimCard simCard) {
        this.simCard = simCard;
    }
}
