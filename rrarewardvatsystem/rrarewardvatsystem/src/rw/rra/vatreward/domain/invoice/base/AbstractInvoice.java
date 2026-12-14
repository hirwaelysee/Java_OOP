package rw.rra.vatreward.domain.invoice.base;

abstract public class AbstractInvoice {
    public void displayLanguageMenu(){
        System.out.println("1. Kinyarwanda");
        System.out.println("2. English");
        System.out.println("3. French");
        System.out.println("4. Exit");
    }

    protected abstract void displayInvoiceStatus(int language);
}
