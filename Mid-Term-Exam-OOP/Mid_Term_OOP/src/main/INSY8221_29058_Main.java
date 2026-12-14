package main;

import declaration.INSY8221_29058_Declaration;
import payment.INSY8221_29058_Payment;
import tax_account.INSY8221_29058_Tax_Account;
import tax_payer.INSY8221_29058_Tax_Payer;
import java.util.Scanner;

public class INSY8221_29058_Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        INSY8221_29058_Payment[] payments = new INSY8221_29058_Payment[100];
        INSY8221_29058_Tax_Account[] taxAccounts = new INSY8221_29058_Tax_Account[100];
        INSY8221_29058_Tax_Payer[] taxPayer = new  INSY8221_29058_Tax_Payer[100];
        INSY8221_29058_Declaration[] declarations = new INSY8221_29058_Declaration[100];

        int choice = -1;

        while (choice != 0) {
            System.out.println("1. Register taxpayer");
            System.out.println("2. Register tax account");
            System.out.println("3. Submit declaration and calculate Tax");
            System.out.println("4. Make payment");
            System.out.println("5. View tax payer tax summary");
            System.out.println("0. Exit");

            try{
                System.out.println("Enter your choice: ");
                choice = Integer.parseInt(input.nextLine());
            }catch(NumberFormatException e){
                System.out.println("Invalid input Please input a number");
            }

            switch (choice) {
                // registering tax payer
                case 1:
                    // inserting number of tax payers
                    int numberOfTaxPayers= 0;

                    try{
                        System.out.println("Enter number of tax payers you want to register");
                        numberOfTaxPayers = Integer.parseInt(input.nextLine());
                    }catch(Exception e){
                        System.out.println("Invalid input Please input a number");
                    }

                    for(int i = 0; i < numberOfTaxPayers; i++){
                        System.out.println("Enter information for the "+ (i+1) +" payer");
                        // tax payer tin validation
                        String taxPayerTin = "";
                        do{
                            System.out.println("Enter tax payer tin");
                            taxPayerTin = input.nextLine();

                            if(taxPayerTin.length() != 10){
                                System.out.println("Invalid length of taxpayer tin number");
                            }
                            // checking if the tax payer tin is owned by someone else
                            boolean isDuplicated = false;
                            for(int j = 0; j < i; j++){
                                if(taxPayer[j].getTaxPayerTin().equals(taxPayerTin)){
                                    isDuplicated = true;
                                    break;
                                }
                            }
                            if(isDuplicated){
                                System.out.println("Tax payer tin already exists");
                                taxPayerTin = "";
                            }
                        }while(taxPayerTin.length() != 10);

                        // tax payer name
                        String taxPayerName = "";
                        do{
                            System.out.println("Enter tax payer name");
                            taxPayerName = input.nextLine();
                            if(taxPayerName.isEmpty()){
                                System.out.println("Tax Payer name cannot be empty");
                            }
                        }while(taxPayerName.isEmpty());

                        // tax payer age validation
                        int taxpayerAge = 0;
                        do{
                            try{
                                System.out.println("Please enter a tax payer age it should be above 18");
                                taxpayerAge = Integer.parseInt(input.nextLine());
                                if(taxpayerAge < 18){
                                    System.out.println("Tax payer age should be above 18 try again");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Please enter a number for tax payer age");
                            }

                        }while(taxpayerAge<18);


                        // if he/ she will enter the email or age
                        int receiver = 0;
                        do {
                            System.out.println("1. Enter 1 if you want to register phone number and email");
                            System.out.println("2. Enter 2 if you don't want to register the phone number and email");
                            receiver = Integer.parseInt(input.nextLine());
                        }while(receiver<1 || receiver>2);

                        if(receiver == 1){
                            // taxpayer phone number retries
                            String taxpayerPhone = "";
                            do{
                                System.out.println("Enter tax payer phone number it should be 10 numbers");
                                taxpayerPhone = input.nextLine();
                                if(taxpayerPhone.length() != 10){
                                    System.out.println("Invalid length of taxpayer phone it should be 10");
                                }

                            }while(taxpayerPhone.length() != 10);

                            // taxpayer email
                            String taxpayerEmail = "";
                            do{
                                System.out.println("Enter tax payer email address");
                                taxpayerEmail = input.nextLine();

                                if(taxpayerEmail.isEmpty()){
                                    System.out.println("Tax Payer email address cannot be empty");
                                }
                            }while(taxpayerEmail.isEmpty());

                            // object creation
                            INSY8221_29058_Tax_Payer obj1 = new INSY8221_29058_Tax_Payer(taxpayerPhone, taxpayerEmail, taxpayerAge, taxpayerPhone, taxpayerEmail);
                            taxPayer[i] = obj1;
                        }
                        else{
                            INSY8221_29058_Tax_Payer obj1 = new INSY8221_29058_Tax_Payer(taxPayerTin, taxPayerName, taxpayerAge);
                            taxPayer[i] = obj1;
                        }
                    }

                    // displaying information of registered tax payers.
//                    for(int i = 0; i < taxPayer.length; i++){
//                        taxPayer[i].displayInformation();
//                    }

                break;
                // registering tax account
                case 2:
                    int numberOfAccounts = 0;
                    do{
                        try{
                            System.out.println("Please enter the number of account you want to register the account");
                            numberOfAccounts = Integer.parseInt(input.nextLine());
                        }catch(NumberFormatException e){
                            System.out.println("Please enter a number");
                        }
                    }while(numberOfAccounts<1);

                    for(int i = 0; i < numberOfAccounts; i++){
                        // entering an account number
                        String accountNumber = "";
                        do{
                            System.out.println("Enter account number");
                            accountNumber = input.nextLine();
                            if(accountNumber.isEmpty()){
                                System.out.println("Account number cannot be empty");
                            }

                            boolean isDuplicate = false;
                            for (int k = 0; k < i; k++) {
                                if (taxAccounts[k].getAccountNumber().equals(accountNumber)) {
                                    isDuplicate = true;
                                    break;
                                }
                            }
                            if (isDuplicate) {
                                System.out.println("Account number already in use please use a different account number");
                                accountNumber = "";
                            }
                        }while(accountNumber.isEmpty());

                        // tax payer tin and checking if it is registered
                        String taxPayerTin = "";
                        do{
                            System.out.println("Enter tax payer tin");
                            taxPayerTin = input.nextLine();

                            if(taxPayerTin.length() != 10){
                                System.out.println("Invalid length of taxpayer tin number");
                            }
                          //checking if the tax payer tin is owned by someone else
                            boolean isThere = false;
                            for(int j = 0; j < taxPayer.length; j++){
                                if(taxPayer[j].getTaxPayerTin().equals(taxPayerTin)){
                                    isThere = true;
                                    break;
                                }
                            }
                            if(!isThere){
                                System.out.println("Tax payer tin is not valid and registered");
                                taxPayerTin = "";
                            }
                        }while(taxPayerTin.length() != 10);

                        // taxtype and assigning the tax rate
                        String taxType = "";
                        int taxChoice = 0;
                        int taxRate = 0;
                        do{
                            try{
                                System.out.println("Enter tax payer type");
                                System.out.println("Enter 1 for VAT (18%)");
                                System.out.println("Enter 2 for PAYE (15%)");
                                System.out.println("Enter 3 for Income Tax (30%)");

                                taxChoice = Integer.parseInt(input.nextLine());
                                if(taxChoice<1 || taxChoice>3){
                                    System.out.println("Tax payer type cannot be empty");
                                }
                            }catch (NumberFormatException e){
                                System.out.println("Enter a number for the choice between 1 and 3");
                            }

                        }while(taxChoice <1 || taxChoice>3);

                        switch (taxChoice){
                            case 1:
                                taxRate = 18;
                                taxType = "VAT";
                            break;
                            case 2:
                                taxRate = 15;
                                taxType = "PAYE";
                            break;
                            case 3:
                                taxRate = 30;
                                taxType = "Income Tax";
                            break;
                        }

                        // account status
                        String accountStatus = "";
                        do{
                            System.out.println("Enter account status either Frozen, Active, Archived");
                            accountStatus = input.nextLine();
                            if(accountStatus.isEmpty()){
                                System.out.println("Account status cannot be empty");
                            }
                        }while(accountStatus.isEmpty());

                        INSY8221_29058_Tax_Account obj1 = new INSY8221_29058_Tax_Account(accountNumber, taxPayerTin, taxType, accountStatus);
                        taxAccounts[i]= obj1;
                    }
                break;
                // submit declaration and calculate tax
                case 3:
                    int declarationNumber = 0;
                    do{
                        try{
                            System.out.println("Enter number of declaration you want to make");
                            declarationNumber = Integer.parseInt(input.nextLine());
                            if(declarationNumber < 1){
                                System.out.println("declaration number can not be less than 1");
                            }
                        }catch(NumberFormatException e){
                            System.out.println("Please enter a number declaration number should be a number");
                        }

                    }while(declarationNumber<1);


                    for(int i = 0; i < declarationNumber; i++){
                        INSY8221_29058_Tax_Account targetAccount = null;
                        // declaration id
                        String declarationID = "";
                        do{
                            System.out.println("Enter declaration ID");
                            declarationID = input.nextLine();
                            if(declarationID.isEmpty()){
                                System.out.println("declaration ID cannot be empty");
                            }
                            boolean isDuplicate = false;
                            for (int k = 0; k < i; k++) {
                                if (declarations[k].getDeclarationId().equals(declarationID)) {
                                    isDuplicate = true;
                                    break;
                                }
                            }
                            if (isDuplicate) {
                                System.out.println("Declaration id already taken please register a new declaration id:");
                                declarationID = "";
                            }
                        }while(declarationID.isEmpty());

                        // account Number
                        String accountNumber = "";
                        do{
                            System.out.println("Enter account number");
                            accountNumber = input.nextLine();
                            if(accountNumber.isEmpty()){
                                System.out.println("Account number cannot be empty");
                            }
                            // checking if the tax account is registered
                            boolean isThere = false;
                            for(int j=0; j<taxAccounts.length;j++){
                                if(taxAccounts[i].getAccountNumber().equals(accountNumber)){
                                    targetAccount = taxAccounts[i];
                                    isThere = true;
                                    break;
                                }
                            }
                            if(!isThere){
                                System.out.println("Account number doesn't exist first register an account");
                                accountNumber = "";
                            }
                        }while(accountNumber.isEmpty());

                        // taxable amount
                        double taxableAmount = 0;
                        do{
                            try{
                                System.out.println("Enter taxable amount");
                                taxableAmount = Double.parseDouble(input.nextLine());
                                if(taxableAmount < 0){
                                    System.out.println("Invalid taxable amount");
                                }
                            }catch (NumberFormatException e){
                                System.out.println("Taxable amount should be a number");
                            }
                        }while(taxableAmount < 0);

                        double declaredTax = 0;
                        String taxType = targetAccount.getTaxType();

                        INSY8221_29058_Declaration calcHelper = new INSY8221_29058_Declaration("", "", 0.0, 0.0);

                        if(taxType.equals("VAT")){
                            declaredTax = calcHelper.calculateTax(taxableAmount);
                        } else if (taxType.equals("PAYE")) {
                            declaredTax = calcHelper.calculateTax(taxableAmount,0.15);
                        } else if (taxType.equals("Income Tax")) {
                            declaredTax = calcHelper.calculateTax(taxableAmount,0.30);
                        }


                        INSY8221_29058_Declaration obj1 = new INSY8221_29058_Declaration(declarationID, accountNumber, taxableAmount, declaredTax);
                        declarations[i] = obj1;
                    }
                    // displaying infomration of declaration
                    for(int i = 0; i < declarations.length; i++){
                        declarations[i].displayDeclarationInformation();
                    }
                break;

                // make payment
                case 4:
                    int numberOfPayment = 0;
                    // number of payments
                    do{
                        try{
                            System.out.println("Enter number of payment");
                            numberOfPayment = Integer.parseInt(input.nextLine());

                            if(numberOfPayment<0){
                                System.out.println("Number of payment can't be less than zero");
                            }
                        }catch (NumberFormatException e){
                            System.out.println("Number of payment should be a number");
                        }
                    }while(numberOfPayment<0);

                    for(int i=0; i<numberOfPayment; i++){
                        //payment id
                        String paymentId = "";
                        do{
                            System.out.println("Enter the payment id");
                            paymentId = input.nextLine();

                            if(paymentId.isEmpty()){
                                System.out.println("Payment id can not be empty");
                            }

                            boolean isDuplicate = false;
                            for(int j=0; j<i; j++){
                                if(payments[j].getPaymentId().equals(paymentId)){
                                    isDuplicate = true;
                                    break;
                                }
                            }
                            if(isDuplicate){
                                System.out.println("The payment id is already taken");
                                paymentId = "";
                            }
                        }while(paymentId.isEmpty());

                        // declaration id
                        String declarationId = "";
                        do{
                            System.out.println("Enter the declaration id");
                            declarationId = input.nextLine();

                            if(declarationId.isEmpty()){
                                System.out.println("declaration id can't be empty");
                            }
                            // checking if the declaration id exist
                            boolean isThere = false;
                            for(int j=0; j<declarations.length;j++){
                                if(declarations[i].getDeclarationId().equals(declarationId)){
                                    isThere = true;
                                    break;
                                }
                            }
                            if(!isThere){
                                System.out.println("Declaration is not registered please register it");
                                declarationId = "";
                            }
                        }while(declarationId.isEmpty());

                        // amount Paid
                        double amountPaid=0;
                        do{
                            try{
                                System.out.println("Enter the amount Paid");
                                amountPaid = Integer.parseInt(input.nextLine());

                            }catch (NumberFormatException e){
                                System.out.println("Amount paid should be a number");
                            }
                        }while(amountPaid<0);
                    }

                break;
                // view tax payer summary
                case 5:
                    if(declarations == null){
                        System.out.println("No declarations");
                        break;
                    }
                    // demonstrate tax payer information
                    for(int i = 0; i < taxPayer.length; i++){
                        taxPayer[i].displayInformation();
                    }
                break;
                default:
                    System.out.println("Invalid choice Please input choice between 1 and 5");
                break;
            }
        }
        input.close();
    }
}
