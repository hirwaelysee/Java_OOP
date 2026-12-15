package rw.rra.service;

import rw.rra.exception.RecordNotFoundException;
import rw.rra.model.Declaration;
import rw.rra.model.Payment;
import rw.rra.model.TaxAccount;
import rw.rra.model.Taxpayer;

import java.util.ArrayList;

public class TaxService {

    public static Taxpayer findTaxpayer(String tin, ArrayList<Taxpayer> list) throws RecordNotFoundException {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getTaxpayerTin().equals(tin.trim())) {
                return list.get(i);
            }
        }
        throw new RecordNotFoundException("Error: No taxpayer found with TIN " + tin.trim());
    }

    public static TaxAccount findAccount(String accountNumber, ArrayList<TaxAccount> list) throws RecordNotFoundException {
        for (TaxAccount a : list) {
            if (a.getAccountNumber().equalsIgnoreCase(accountNumber.trim())) {
                return a;
            }
        }
        throw new RecordNotFoundException("Error: No tax account found with number " + accountNumber.trim());
    }

    public static Declaration findDeclaration(String declarationId, ArrayList<Declaration> list) throws RecordNotFoundException {
        for (Declaration d : list) {
            if (d.getDeclarationId().equalsIgnoreCase(declarationId.trim())) {
                return d;
            }
        }
        throw new RecordNotFoundException("Error: No declaration found with ID " + declarationId.trim());
    }

    public static TaxAccount findAccountByTin(String tin, ArrayList<TaxAccount> list) {
        for (TaxAccount a : list) {
            if (a.getTaxpayerTin().equals(tin)) {
                return a;
            }
        }
        return null;
    }

    public static double getTotalPaid(String declarationId, ArrayList<Payment> list) {
        double total = 0;
        for (Payment p : list) {
            if (p.getDeclarationId().equalsIgnoreCase(declarationId)) {
                total = total + p.getAmountPaid();
            }
        }
        return total;
    }

    public static double getBalance(Declaration declaration, ArrayList<Payment> list) {
        return declaration.getDeclaredTax() - getTotalPaid(declaration.getDeclarationId(), list);
    }
}
