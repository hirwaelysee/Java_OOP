package rw.rra.vatreward.domain.registration.reward;

import rw.rra.vatreward.domain.consumer.profile.Consumer;
import rw.rra.vatreward.domain.invoice.ebm.EBMInvoice;
import rw.rra.vatreward.domain.registration.Composition.CombinedReward;

import java.time.LocalDate;

public class VATRewardRegistration extends CombinedReward {
    private int rewardId;
    private String consumerName;
    private String nationalId;
    private String phoneNumber;
    private String invoiceNumber;
    private LocalDate invoiceDate;
    private double purchaseAmount;

    public VATRewardRegistration(Consumer consumer, EBMInvoice invoice, int rewardId, String consumerName, String nationalId, String phoneNumber, String invoiceNumber, LocalDate invoiceDate, double purchaseAmount) {
        super(consumer, invoice);
        this.rewardId = rewardId;
        this.consumerName = consumerName;
        this.nationalId = nationalId;
        this.phoneNumber = phoneNumber;
        this.invoiceNumber = invoiceNumber;
        this.invoiceDate = invoiceDate;
        this.purchaseAmount = purchaseAmount;
    }

    public VATRewardRegistration(){};

    public int getRewardId() {
        return rewardId;
    }

    public void setRewardId(int rewardId) {
        this.rewardId = rewardId;
    }

    public String getConsumerName() {
        return consumerName;
    }

    public void setConsumerName(String consumerName) {
        this.consumerName = consumerName;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public double getPurchaseAmount() {
        return purchaseAmount;
    }

    public void setPurchaseAmount(double purchaseAmount) {
        this.purchaseAmount = purchaseAmount;
    }
}
