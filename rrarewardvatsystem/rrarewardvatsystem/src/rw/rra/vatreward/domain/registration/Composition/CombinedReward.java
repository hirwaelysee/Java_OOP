package rw.rra.vatreward.domain.registration.Composition;

import rw.rra.vatreward.domain.consumer.profile.Consumer;
import rw.rra.vatreward.domain.invoice.ebm.EBMInvoice;

public class CombinedReward {
    private Consumer consumer;
    private EBMInvoice invoice;

    public CombinedReward(Consumer consumer, EBMInvoice invoice) {
        this.consumer = consumer;
        this.invoice = invoice;
    }

    public CombinedReward(){};

    public Consumer getConsumer() {
        return consumer;
    }

    public void setConsumer(Consumer consumer) {
        this.consumer = consumer;
    }

    public EBMInvoice getInvoice() { return invoice;}

    public void setInvoice(EBMInvoice invoice) { this.invoice = invoice;}
}
