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

                    taxPayer = new INSY8221_29058_Tax_Payer[numberOfTaxPayers];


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
                    for(int i = 0; i < taxPayer.length; i++){
                        taxPayer[i].displayInformation();
                    }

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

                    taxAccounts = new INSY8221_29058_Tax_Account[numberOfAccounts];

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
                                System.out.println("Flight ID already in use. Please enter a different flight ID:");
                                accountNumber = "";
                            }
                        }while(accountNumber.isEmpty());

                        // tax payer tin
                        String taxPayerTin = "";
                        do{
                            System.out.println("Enter tax payer tin");
                            taxPayerTin = input.nextLine();

                            if(taxPayerTin.length() != 10){
                                System.out.println("Invalid length of taxpayer tin number");
                            }
                            // checking if the tax payer tin is owned by someone else
//                            boolean isThere = false;
//                            for(int j = 0; j < taxPayer.length; j++){
//                                if(taxPayer[j].getTaxPayerTin().equals(taxPayerTin)){
//                                    isThere = true;
//                                    break;
//                                }
//                            }
//                            if(!isThere){
//                                System.out.println("Tax payer tin is not valid and registered");
//                                taxPayerTin = "";
//                            }
                        }while(taxPayerTin.length() != 10);

                        // taxtype
                        String taxType = "";
                        do{
                            System.out.println("Enter tax payer type");
                            taxType = input.nextLine();
                            if(taxType.isEmpty()){
                                System.out.println("Tax payer type cannot be empty");
                            }
                        }while(taxType.isEmpty());

                        // account status
                        String accountStatus = "";
                        do{
                            System.out.println("Enter account status");
                            accountStatus = input.nextLine();
                            if(accountStatus.isEmpty()){
                                System.out.println("Account status cannot be empty");
                            }
                        }while(accountStatus.isEmpty());

                        INSY8221_29058_Tax_Account obj1 = new INSY8221_29058_Tax_Account(accountNumber, taxPayerTin, taxType, accountStatus);
                        taxAccounts[i]= obj1;
                    }
                    // displaying information of tax accounts
                    for(int i = 0; i < taxAccounts.length; i++){
                        taxAccounts[i].displayTaxPayerInformation();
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

                    declarations = new INSY8221_29058_Declaration[declarationNumber];

                    for(int i = 0; i < declarationNumber; i++){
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
                                System.out.println("Flight ID already in use. Please enter a different flight ID:");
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

                        }while(accountNumber.isEmpty());

                        // taxable amount
                        double taxableAmount = 0;
                        do{
                            System.out.println("Enter taxable amount");
                            taxableAmount = Double.parseDouble(input.nextLine());
                            if(taxableAmount < 0){
                                System.out.println("Invalid taxable amount");
                            }
                        }while(taxableAmount < 0);

                        // declared tax
                        double declaredTax = 0;
                        do{
                            try{
                                System.out.println("Enter tax payer tin");
                                declaredTax = Double.parseDouble(input.nextLine());
                                if(declaredTax != 18 || declaredTax != 30){
                                    System.out.println("Declared Tax should be between 18 and 30");
                                }
                            }catch(NumberFormatException e){
                                System.out.println("Please Insert a number");
                            }

                        }while(declaredTax != 18 || declaredTax != 30);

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
