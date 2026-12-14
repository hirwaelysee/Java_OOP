package rw.rra.vatreward.domain.invoice.ebm;

import rw.rra.vatreward.domain.invoice.base.AbstractInvoice;

public class EBMInvoice extends AbstractInvoice {
    @Override
    public void displayInvoiceStatus(int language) {
        switch (language){
            case 1:
                System.out.println("Invoice yae yanditswe neza");
                break;
            case 2:
                System.out.println("Your Invoice is written correctly!");
                break;
            case 3:
                System.out.println("Votre Invoice est bien correct");
                break;
        }
    }
}
