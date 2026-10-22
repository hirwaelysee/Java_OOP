package main;

import java.util.Scanner;
import bankBranch.BankBranch;
import customer.Customer;
import guarantor.Guarantor;
import loanApplication.LoanApplication;
import loanOfficer.LoanOfficer;
import loanProduct.LoanProduct;
import loanRepayment.LoanRepayment;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // System storage arrays
        BankBranch[] bankBranches = null;
        Customer[] customers = null;
        LoanOfficer[] loanOfficers = null;
        LoanProduct[] loanProducts = null;
        Guarantor[] guarantors = null;
        LoanApplication[] loanApplications = null;
        // Parallel status tracking array maintained in Main
        String[] applicationStatuses = null;
        LoanRepayment[] loanRepayments = null;

        int choice = -1;

        while (choice != 0) {
            System.out.println("================= Loan Application Management System =================");
            System.out.println("1. Register Bank Branch");
            System.out.println("2. Register Customer");
            System.out.println("3. Register Loan Officer");
            System.out.println("4. Register Loan Product");
            System.out.println("5. Register Guarantor");
            System.out.println("6. Submit Loan Application");
            System.out.println("7. Review Loan Application");
            System.out.println("8. Approve / Reject Loan Application");
            System.out.println("9. Record Loan Repayment");
            System.out.println("10. View Loan Summary / Records");
            System.out.println("0. Exit");
            System.out.println("Enter the front number for the service:");

            // validation of the choice entered when it's not a number
            // the continue to jump over the top in case it's wrong
            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: please enter a number between 0 and 10");
                continue;
            }

            switch (choice) {
                // Register Bank Branch
                case 1:
                    System.out.println("Enter number of bank branches you want to register:");
                    int numberOfBranches = 0;
                    do {
                        try {
                            numberOfBranches = Integer.parseInt(input.nextLine());
                            if (numberOfBranches < 1) {
                                System.out.println("Please enter a number greater than 0");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a valid number");
                        }
                    } while (numberOfBranches < 1);

                    // Preserve previously registered bank branches
                    int prevBranchCount = (bankBranches == null) ? 0 : bankBranches.length;
                    BankBranch[] updatedBranches = new BankBranch[prevBranchCount + numberOfBranches];
                    for (int oldIdx = 0; oldIdx < prevBranchCount; oldIdx++) {
                        updatedBranches[oldIdx] = bankBranches[oldIdx];
                    }
                    bankBranches = updatedBranches;

                    for (int i = prevBranchCount; i < bankBranches.length; i++) {
                        System.out.println("Enter details for branch " + (i + 1) + ":");

                        // Branch ID validation and uniqueness check
                        int branchId = 0;
                        do {
                            try {
                                System.out.println("Enter branch ID:");
                                branchId = Integer.parseInt(input.nextLine());
                                if (branchId < 1) {
                                    System.out.println("Branch ID cannot be less than 1");
                                    continue;
                                }

                                // checking if the id is already registered
                                boolean isDuplicate = false;
                                for (int k = 0; k < i; k++) {
                                    if (bankBranches[k] != null && bankBranches[k].getBranchId() == branchId) {
                                        isDuplicate = true;
                                        break;
                                    }
                                }
                                if (isDuplicate) {
                                    System.out.println("Branch ID already in use. Please enter a different branch ID:");
                                    branchId = 0;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric ID");
                            }
                        } while (branchId < 1);

                        // Branch Name
                        String branchName = "";
                        do {
                            System.out.println("Enter branch name:");
                            branchName = input.nextLine().trim();
                            if (branchName.isEmpty()) {
                                System.out.println("Branch name cannot be empty. Please enter branch name:");
                            }
                        } while (branchName.isEmpty());

                        // Branch Code validation and uniqueness check
                        String branchCode = "";
                        do {
                            System.out.println("Enter branch code e.g. BR001");
                            branchCode = input.nextLine().trim();
                            if (branchCode.isEmpty()) {
                                System.out.println("Branch code cannot be empty. Please enter branch code:");
                                continue;
                            }

                            boolean isDuplicate = false;
                            for (int k = 0; k < i; k++) {
                                if (bankBranches[k] != null && bankBranches[k].getBranchCode().equalsIgnoreCase(branchCode)) {
                                    isDuplicate = true;
                                    break;
                                }
                            }
                            if (isDuplicate) {
                                System.out.println("Branch code already in use. Please enter a unique branch code:");
                                branchCode = "";
                            }
                        } while (branchCode.isEmpty());

                        // Branch Location
                        String branchLocation = "";
                        do {
                            System.out.println("Enter branch location:");
                            branchLocation = input.nextLine().trim();
                            if (branchLocation.isEmpty()) {
                                System.out.println("Branch location cannot be empty. Please enter branch location:");
                            }
                        } while (branchLocation.isEmpty());

                        // Branch Manager
                        String branchManager = "";
                        do {
                            System.out.println("Enter branch manager:");
                            branchManager = input.nextLine().trim();
                            if (branchManager.isEmpty()) {
                                System.out.println("Branch manager cannot be empty. Please enter branch manager:");
                            }
                        } while (branchManager.isEmpty());

                        bankBranches[i] = new BankBranch(branchId, branchName, branchCode, branchLocation, branchManager);
                    }

                    System.out.println("Registered Bank Branches:");
                    for (int i = 0; i < bankBranches.length; i++) {
                        bankBranches[i].getBranchInformation();
                    }
                    break;

                // Register Customer
                case 2:
                    // registering number of customers and validations

                    System.out.println("Enter number of customers you want to register:");
                    int numberOfCustomers = 0;
                    do {
                        try {
                            numberOfCustomers = Integer.parseInt(input.nextLine());
                            if (numberOfCustomers < 1) {
                                System.out.println("Please enter a number greater than 0");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a valid number");
                        }
                    } while (numberOfCustomers < 1);

                    int prevCustCount = (customers == null) ? 0 : customers.length;
                    Customer[] updatedCustomers = new Customer[prevCustCount + numberOfCustomers];
                    for (int oldIdx = 0; oldIdx < prevCustCount; oldIdx++) {
                        updatedCustomers[oldIdx] = customers[oldIdx];
                    }
                    customers = updatedCustomers;

                    for (int i = prevCustCount; i < customers.length; i++) {
                        System.out.println("Enter information for customer " + (i + 1) + ":");

                        // Customer ID validation and uniqueness
                        int customerId = 0;
                        do {
                            try {
                                System.out.println("Enter customer ID:");
                                customerId = Integer.parseInt(input.nextLine());
                                if (customerId < 1) {
                                    System.out.println("Customer ID cannot be less than 1");
                                    continue;
                                }

                                boolean isDuplicate = false;
                                for (int k = 0; k < i; k++) {
                                    if (customers[k] != null && customers[k].getCustomerId() == customerId) {
                                        isDuplicate = true;
                                        break;
                                    }
                                }
                                if (isDuplicate) {
                                    System.out.println("Customer ID already in use. Please enter a different ID:");
                                    customerId = 0;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric ID");
                            }
                        } while (customerId < 1);

                        // Customer Name
                        String customerName = "";
                        do {
                            System.out.println("Enter customer name:");
                            customerName = input.nextLine().trim();
                            if (customerName.isEmpty()) {
                                System.out.println("Customer name cannot be empty. Please enter customer name:");
                            }
                        } while (customerName.isEmpty());

                        // Customer Age (18-100)
                        int customerAge = 0;
                        do {
                            try {
                                System.out.println("Enter customer age (18 - 100):");
                                customerAge = Integer.parseInt(input.nextLine());
                                if (customerAge < 18 || customerAge > 100) {
                                    System.out.println("Customer age must be between 18 and 100");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a valid age");
                            }
                        } while (customerAge < 18 || customerAge > 100);

                        // Overloaded constructor prompt
                        int provideDetails = 0;
                        do {
                            try {
                                System.out.println("Enter 1 if you want to enter email and monthly income:");
                                System.out.println("Enter 2 if you want to skip email and monthly income (defaults):");
                                provideDetails = Integer.parseInt(input.nextLine());
                                if (provideDetails != 1 && provideDetails != 2) {
                                    System.out.println("Please enter 1 or 2");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter 1 or 2");
                            }
                        } while (provideDetails != 1 && provideDetails != 2);

                        if (provideDetails == 1) {
                            String customerEmail = "";
                            do {
                                System.out.println("Enter customer email:");
                                customerEmail = input.nextLine().trim();
                                if (customerEmail.isEmpty() || !customerEmail.contains("@") || !customerEmail.contains(".") || customerEmail.indexOf('@') >= customerEmail.lastIndexOf('.')) {
                                    System.out.println("Invalid email format (must include '@' and '.'). Please enter valid email:");
                                    customerEmail = "";
                                }
                            } while (customerEmail.isEmpty());

                            double monthlyIncome = 0.0;
                            do {
                                try {
                                    System.out.println("Enter monthly income:");
                                    monthlyIncome = Double.parseDouble(input.nextLine());
                                    if (monthlyIncome <= 0) {
                                        System.out.println("Monthly income must be greater than 0");
                                    }
                                } catch (NumberFormatException e) {
                                    System.out.println("Invalid input: please enter a valid numeric income");
                                }
                            } while (monthlyIncome <= 0);

                            customers[i] = new Customer(customerId, customerName, customerEmail, customerAge, monthlyIncome);
                        } else {
                            // Constructor chaining to this(customerId, customerName, "Not provided", customerAge, 0.0)
                            customers[i] = new Customer(customerId, customerName, customerAge);
                        }
                    }

                    // displaying registered customers
                    System.out.println("Registered Customers:");
                    for (int i = 0; i < customers.length; i++) {
                        customers[i].customerInformation();
                    }
                    break;

                // Register Loan Officer
                case 3:
                    if (bankBranches == null) {
                        System.out.println("Prerequisite missing: You must register at least one Bank Branch first!");
                        break;
                    }

                    //validation of number of officers
                    System.out.println("Enter number of loan officers you want to register:");
                    int numberOfOfficers = 0;
                    do {
                        try {
                            numberOfOfficers = Integer.parseInt(input.nextLine());
                            if (numberOfOfficers < 1) {
                                System.out.println("Please enter a number greater than 0");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a valid number");
                        }
                    } while (numberOfOfficers < 1);

                    // to remember registered bank branches
                    int prevOfficerCount = (loanOfficers == null) ? 0 : loanOfficers.length;
                    LoanOfficer[] updatedOfficers = new LoanOfficer[prevOfficerCount + numberOfOfficers];
                    for (int oldIdx = 0; oldIdx < prevOfficerCount; oldIdx++) {
                        updatedOfficers[oldIdx] = loanOfficers[oldIdx];
                    }
                    loanOfficers = updatedOfficers;

                    for (int i = prevOfficerCount; i < loanOfficers.length; i++) {
                        System.out.println("Enter details for loan officer " + (i + 1) + ":");

                        // Officer ID validation and uniqueness
                        int officerId = 0;
                        do {
                            try {
                                System.out.println("Enter officer ID:");
                                officerId = Integer.parseInt(input.nextLine());
                                if (officerId < 1) {
                                    System.out.println("Officer ID cannot be less than 1");
                                    continue;
                                }

                                boolean isDuplicate = false;
                                for (int k = 0; k < i; k++) {
                                    if (loanOfficers[k] != null && loanOfficers[k].getOfficerId() == officerId) {
                                        isDuplicate = true;
                                        break;
                                    }
                                }
                                if (isDuplicate) {
                                    System.out.println("Officer ID already in use. Please enter a different officer ID:");
                                    officerId = 0;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric ID");
                            }
                        } while (officerId < 1);

                        // Officer Name
                        String officerName = "";
                        do {
                            System.out.println("Enter officer name:");
                            officerName = input.nextLine().trim();
                            if (officerName.isEmpty()) {
                                System.out.println("Officer name cannot be empty. Please enter officer name:");
                            }
                        } while (officerName.isEmpty());

                        // Officer Email and its validation
                        String officerEmail = "";
                        do {
                            System.out.println("Enter officer email:");
                            officerEmail = input.nextLine().trim();
                            if (officerEmail.isEmpty() || !officerEmail.contains("@") || !officerEmail.contains(".") || officerEmail.indexOf('@') >= officerEmail.lastIndexOf('.')) {
                                System.out.println("Invalid email format (must include '@' and '.'). Please enter valid email:");
                                officerEmail = "";
                            }
                        } while (officerEmail.isEmpty());

                        // Years of Experience (>= 0)
                        int yearsOfExperience = -1;
                        do {
                            try {
                                System.out.println("Enter years of experience (>= 0):");
                                yearsOfExperience = Integer.parseInt(input.nextLine());
                                if (yearsOfExperience < 0) {
                                    System.out.println("Years of experience cannot be negative");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a valid number");
                            }
                        } while (yearsOfExperience < 0);

                        // Linking to an existing BankBranch using Branch ID
                        BankBranch selectedBranch = null;
                        do {
                            try {
                                // first display the available branches
                                System.out.println("Available branches:");
                                for (int b = 0; b < bankBranches.length; b++) {
                                    if (bankBranches[b] != null) {
                                        System.out.println("ID: " + bankBranches[b].getBranchId() + " | Name: " + bankBranches[b].getBranchName());
                                    }
                                }
                                System.out.println("Enter branch ID to assign this officer to:");
                                int bId = Integer.parseInt(input.nextLine());

                                // checks if the branch is available in registered branches
                                for (int b = 0; b < bankBranches.length; b++) {
                                    if (bankBranches[b] != null && bankBranches[b].getBranchId() == bId) {
                                        selectedBranch = bankBranches[b];
                                        break;
                                    }
                                }
                                if (selectedBranch == null) {
                                    System.out.println("Bank branch not found with ID: " + bId + ". Please try again.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric branch ID");
                            }
                        } while (selectedBranch == null);

                        loanOfficers[i] = new LoanOfficer(officerId, officerName, officerEmail, yearsOfExperience, selectedBranch);
                    }

                    System.out.println("Registered Loan Officers:");
                    for (int i = 0; i < loanOfficers.length; i++) {
                        loanOfficers[i].displayLoanOfficerDetails();
                    }
                    break;

                // Register Loan Product
                case 4:
                    // validation of loan products number
                    System.out.println("Enter number of loan products you want to register:");
                    int numberOfProducts = 0;
                    do {
                        try {
                            numberOfProducts = Integer.parseInt(input.nextLine());
                            if (numberOfProducts < 1) {
                                System.out.println("Please enter a number greater than 0");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a valid number");
                        }
                    } while (numberOfProducts < 1);

                    int prevProductCount = (loanProducts == null) ? 0 : loanProducts.length;
                    LoanProduct[] updatedProducts = new LoanProduct[prevProductCount + numberOfProducts];
                    for (int oldIdx = 0; oldIdx < prevProductCount; oldIdx++) {
                        updatedProducts[oldIdx] = loanProducts[oldIdx];
                    }
                    loanProducts = updatedProducts;

                    for (int i = prevProductCount; i < loanProducts.length; i++) {
                        System.out.println("Enter details for loan product " + (i + 1) + ":");

                        // Product ID validation and uniqueness
                        int productId = 0;
                        do {
                            try {
                                System.out.println("Enter product ID:");
                                productId = Integer.parseInt(input.nextLine());
                                if (productId < 1) {
                                    System.out.println("Product ID cannot be less than 1");
                                    continue;
                                }

                                boolean isDuplicate = false;
                                for (int k = 0; k < i; k++) {
                                    if (loanProducts[k] != null && loanProducts[k].getProductId() == productId) {
                                        isDuplicate = true;
                                        break;
                                    }
                                }
                                if (isDuplicate) {
                                    System.out.println("Product ID already in use. Please enter a different product ID:");
                                    productId = 0;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric ID");
                            }
                        } while (productId < 1);

                        // Product Name and it's validation
                        String productName = "";
                        do {
                            System.out.println("Enter product name:");
                            productName = input.nextLine().trim();
                            if (productName.isEmpty()) {
                                System.out.println("Product name cannot be empty. Please enter product name:");
                            }
                        } while (productName.isEmpty());

                        // Interest Rate (> 0 and <= 30%)
                        // validation of interest rate
                        double interestRate = 0.0;
                        do {
                            try {
                                System.out.println("Enter annual interest rate (> 0 and <= 30%):");
                                interestRate = Double.parseDouble(input.nextLine());
                                if (interestRate <= 0 || interestRate > 30.0) {
                                    System.out.println("Interest rate must be greater than 0 and less than or equal to 30%");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a valid decimal number");
                            }
                        } while (interestRate <= 0 || interestRate > 30.0);

                        // Maximum Loan Amount (> 0)
                        // validation of maximum loan amount for a loan product
                        double maxLoanAmount = 0.0;
                        do {
                            try {
                                System.out.println("Enter maximum loan amount:");
                                maxLoanAmount = Double.parseDouble(input.nextLine());
                                if (maxLoanAmount <= 0) {
                                    System.out.println("Maximum loan amount must be greater than 0");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a valid loan amount");
                            }
                        } while (maxLoanAmount <= 0);

                        // Maximum Repayment Months (1 - 120)
                        // validation of repayment months of the loan
                        int maxMonths = 0;
                        do {
                            try {
                                System.out.println("Enter maximum repayment months (1 - 120):");
                                maxMonths = Integer.parseInt(input.nextLine());
                                if (maxMonths < 1 || maxMonths > 120) {
                                    System.out.println("Maximum repayment months must be between 1 and 120");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a valid integer");
                            }
                        } while (maxMonths < 1 || maxMonths > 120);

                        loanProducts[i] = new LoanProduct(productId, productName, interestRate, maxLoanAmount, maxMonths);
                    }

                    // demonstration of loan products
                    System.out.println("Registered Loan Products:");
                    for (int i = 0; i < loanProducts.length; i++) {
                        loanProducts[i].displayLoanProduct();
                    }
                    break;

                // Register Guarantor
                case 5:
                    System.out.println("Enter number of guarantors you want to register:");
                    int numberOfGuarantors = 0;
                    do {
                        try {
                            numberOfGuarantors = Integer.parseInt(input.nextLine());
                            if (numberOfGuarantors < 1) {
                                System.out.println("Please enter a number greater than 0");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a valid number");
                        }
                    } while (numberOfGuarantors < 1);

                    int prevGuarCount = (guarantors == null) ? 0 : guarantors.length;
                    Guarantor[] updatedGuarantors = new Guarantor[prevGuarCount + numberOfGuarantors];
                    for (int oldIdx = 0; oldIdx < prevGuarCount; oldIdx++) {
                        updatedGuarantors[oldIdx] = guarantors[oldIdx];
                    }
                    guarantors = updatedGuarantors;

                    for (int i = prevGuarCount; i < guarantors.length; i++) {
                        System.out.println("Enter details for guarantor " + (i + 1) + ":");

                        // Guarantor ID validation and uniqueness
                        int guarantorId = 0;
                        do {
                            try {
                                System.out.println("Enter guarantor ID:");
                                guarantorId = Integer.parseInt(input.nextLine());
                                if (guarantorId < 1) {
                                    System.out.println("Guarantor ID cannot be less than 1");
                                    continue;
                                }

                                boolean isDuplicate = false;
                                for (int k = 0; k < i; k++) {
                                    if (guarantors[k] != null && guarantors[k].getGuarantorId() == guarantorId) {
                                        isDuplicate = true;
                                        break;
                                    }
                                }
                                if (isDuplicate) {
                                    System.out.println("Guarantor ID already in use. Please enter a different ID:");
                                    guarantorId = 0;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric ID");
                            }
                        } while (guarantorId < 1);

                        // Guarantor Name
                        String guarantorName = "";
                        do {
                            System.out.println("Enter guarantor name:");
                            guarantorName = input.nextLine().trim();
                            if (guarantorName.isEmpty()) {
                                System.out.println("Guarantor name cannot be empty. Please enter guarantor name:");
                            }
                        } while (guarantorName.isEmpty());

                        // Guarantor Email
                        String guarantorEmail = "";
                        do {
                            System.out.println("Enter guarantor email:");
                            guarantorEmail = input.nextLine().trim();
                            if (guarantorEmail.isEmpty() || !guarantorEmail.contains("@") || !guarantorEmail.contains(".") || guarantorEmail.indexOf('@') >= guarantorEmail.lastIndexOf('.')) {
                                System.out.println("Invalid email format (must include '@' and '.'). Please enter valid email:");
                                guarantorEmail = "";
                            }
                        } while (guarantorEmail.isEmpty());

                        // Guarantor Phone
                        String guarantorPhone = "";
                        do {
                            System.out.println("Enter guarantor phone:");
                            guarantorPhone = input.nextLine().trim();
                            if (guarantorPhone.isEmpty()) {
                                System.out.println("Guarantor phone cannot be empty. Please enter guarantor phone:");
                            }
                        } while (guarantorPhone.isEmpty());

                        // Guarantor Monthly Income (> 0)
                        double guarantorIncome = 0.0;
                        do {
                            try {
                                System.out.println("Enter guarantor monthly income:");
                                guarantorIncome = Double.parseDouble(input.nextLine());
                                if (guarantorIncome <= 0) {
                                    System.out.println("Monthly income must be greater than 0");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a valid numeric income");
                            }
                        } while (guarantorIncome <= 0);

                        guarantors[i] = new Guarantor(guarantorId, guarantorName, guarantorEmail, guarantorPhone, guarantorIncome);
                    }

                    System.out.println("Registered Guarantors:");
                    for (int i = 0; i < guarantors.length; i++) {
                        guarantors[i].guarantorInformation();
                    }
                    break;

                // Submit Loan Application
                case 6:
                    // to do a loan application you should be a customer, have a loan product and also
                    // guarantors should be registered in order to provide you the loan
                    if (customers == null || loanProducts == null || guarantors == null) {
                        System.out.println("Prerequisite missing: Customers, Loan Products, and Guarantors must all be registered before submitting an application.");
                        break;
                    }

                    // entering a number of loan application someone wants to make
                    System.out.println("Enter number of loan applications you want to submit:");
                    int numberOfApplications = 0;
                    do {
                        try {
                            numberOfApplications = Integer.parseInt(input.nextLine());
                            if (numberOfApplications < 1) {
                                System.out.println("Please enter a number greater than 0");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a valid number");
                        }
                    } while (numberOfApplications < 1);

                    int prevAppCount = (loanApplications == null) ? 0 : loanApplications.length;
                    LoanApplication[] updatedApplications = new LoanApplication[prevAppCount + numberOfApplications];
                    String[] updatedStatuses = new String[prevAppCount + numberOfApplications];

                    for (int oldIdx = 0; oldIdx < prevAppCount; oldIdx++) {
                        updatedApplications[oldIdx] = loanApplications[oldIdx];
                        updatedStatuses[oldIdx] = applicationStatuses[oldIdx];
                    }
                    loanApplications = updatedApplications;
                    applicationStatuses = updatedStatuses;

                    for (int i = prevAppCount; i < loanApplications.length; i++) {
                        System.out.println("Enter details for loan application " + (i + 1) + ":");

                        // Application ID validation and uniqueness
                        int applicationId = 0;
                        do {
                            try {
                                System.out.println("Enter application ID:");
                                applicationId = Integer.parseInt(input.nextLine());
                                if (applicationId < 1) {
                                    System.out.println("Application ID cannot be less than 1");
                                    continue;
                                }

                                boolean isDuplicate = false;
                                for (int k = 0; k < i; k++) {
                                    if (loanApplications[k] != null && loanApplications[k].getApplicationId() == applicationId) {
                                        isDuplicate = true;
                                        break;
                                    }
                                }
                                if (isDuplicate) {
                                    System.out.println("Application ID already in use. Please enter a unique application ID:");
                                    applicationId = 0;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric ID");
                            }
                        } while (applicationId < 1);

                        // Select Customer by ID
                        Customer selectedCustomer = null;
                        do {
                            try {
                                System.out.println("Enter customer ID applying for the loan:");
                                int cId = Integer.parseInt(input.nextLine());
                                for (int j = 0; j < customers.length; j++) {
                                    if (customers[j] != null && customers[j].getCustomerId() == cId) {
                                        selectedCustomer = customers[j];
                                        break;
                                    }
                                }
                                if (selectedCustomer == null) {
                                    System.out.println("Customer not found with ID: " + cId + ". Please try again.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric customer ID");
                            }
                        } while (selectedCustomer == null);

                        // Select Loan Product by ID & check duplicate Pending application
                        LoanProduct selectedProduct = null;
                        do {
                            try {
                                System.out.println("Enter loan product ID:");
                                int pId = Integer.parseInt(input.nextLine());
                                for (int j = 0; j < loanProducts.length; j++) {
                                    if (loanProducts[j] != null && loanProducts[j].getProductId() == pId) {
                                        selectedProduct = loanProducts[j];
                                        break;
                                    }
                                }

                                if (selectedProduct == null) {
                                    System.out.println("Loan product not found with ID: " + pId + ". Please try again.");
                                } else {
                                    // Check duplicate Pending application for same customer and product
                                    boolean hasPending = false;
                                    for (int k = 0; k < i; k++) {
                                        if (loanApplications[k] != null &&
                                                loanApplications[k].getCustomer().getCustomerId() == selectedCustomer.getCustomerId() &&
                                                loanApplications[k].getLoanProduct().getProductId() == selectedProduct.getProductId() &&
                                                applicationStatuses[k].equalsIgnoreCase("Pending")) {
                                            hasPending = true;
                                            break;
                                        }
                                    }
                                    if (hasPending) {
                                        System.out.println("Rejection: This customer already has a 'Pending' application for this loan product! Select another product:");
                                        selectedProduct = null;
                                    }
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric product ID");
                            }
                        } while (selectedProduct == null);

                        // Select Guarantor by ID & enforce customer cannot act as own guarantor
                        Guarantor selectedGuarantor = null;
                        do {
                            try {
                                System.out.println("Enter guarantor ID:");
                                int gId = Integer.parseInt(input.nextLine());
                                for (int j = 0; j < guarantors.length; j++) {
                                    if (guarantors[j] != null && guarantors[j].getGuarantorId() == gId) {
                                        selectedGuarantor = guarantors[j];
                                        break;
                                    }
                                }

                                if (selectedGuarantor == null) {
                                    System.out.println("Guarantor not found with ID: " + gId + ". Please try again.");
                                } else if (selectedCustomer.getCustomerName().equalsIgnoreCase(selectedGuarantor.getGuarantorName()) ||
                                        (!selectedCustomer.getCustomerEmail().equalsIgnoreCase("Not provided") &&
                                                selectedCustomer.getCustomerEmail().equalsIgnoreCase(selectedGuarantor.getGuarantorEmail()))) {
                                    System.out.println("Rejection: Customer cannot act as their own guarantor. Enter a different guarantor ID:");
                                    selectedGuarantor = null;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a numeric guarantor ID");
                            }
                        } while (selectedGuarantor == null);

                        // Requested Loan Amount (> 0)
                        double requestedAmount = 0.0;
                        do {
                            try {
                                System.out.println("Enter requested loan amount:");
                                requestedAmount = Double.parseDouble(input.nextLine());
                                if (requestedAmount <= 0) {
                                    System.out.println("Requested amount must be greater than 0");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input: please enter a valid loan amount");
                            }
                        } while (requestedAmount <= 0);

                        // Explicit casting demonstration: display loan amount as (int) while retaining double
                        int castedLoanAmount = (int) requestedAmount;
                        System.out.println("[Notice] Displaying loan amount as (int): " + castedLoanAmount + " | Original double: " + requestedAmount);

                        loanApplications[i] = new LoanApplication(applicationId, selectedCustomer, selectedProduct, selectedGuarantor, requestedAmount);
                        applicationStatuses[i] = "Pending";
                        System.out.println("Loan application registered successfully with status: Pending.");
                    }
                    break;

                // Review Loan Application
                case 7:
                    if (loanApplications == null) {
                        System.out.println("No loan applications submitted yet!");
                        break;
                    }
                    if (loanOfficers == null) {
                        System.out.println("No loan officers registered to review applications!");
                        break;
                    }

                    // Select reviewing officer
                    LoanOfficer reviewingOfficer = null;
                    do {
                        try {
                            System.out.println("Enter reviewing loan officer ID:");
                            int offId = Integer.parseInt(input.nextLine());
                            for (int j = 0; j < loanOfficers.length; j++) {
                                if (loanOfficers[j] != null && loanOfficers[j].getOfficerId() == offId) {
                                    reviewingOfficer = loanOfficers[j];
                                    break;
                                }
                            }
                            if (reviewingOfficer == null) {
                                System.out.println("Loan officer not found with ID: " + offId + ". Please try again.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a numeric officer ID");
                        }
                    } while (reviewingOfficer == null);

                    int revAppId = 0;
                    do {
                        try {
                            System.out.println("Enter application ID to review:");
                            revAppId = Integer.parseInt(input.nextLine());
                            if (revAppId < 1) {
                                System.out.println("Application ID cannot be less than 1");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a numeric application ID");
                        }
                    } while (revAppId < 1);

                    int foundIdx = -1;
                    for (int i = 0; i < loanApplications.length; i++) {
                        if (loanApplications[i] != null && loanApplications[i].getApplicationId() == revAppId) {
                            foundIdx = i;
                            break;
                        }
                    }

                    if (foundIdx == -1) {
                        System.out.println("No loan application found with ID: " + revAppId);
                    } else {
                        LoanApplication app = loanApplications[foundIdx];
                        app.displayLoanApplicationDetails();
                        System.out.println("Current Status : " + applicationStatuses[foundIdx]);
                        System.out.println("Reviewed by    : " + reviewingOfficer.getOfficerName() + " (Status unchanged)");

                        // Eligibility checks using if / else-if / else
                        Customer c = app.getCustomer();
                        Guarantor g = app.getGuarantor();
                        LoanProduct p = app.getLoanProduct();
                        double amount = app.getRequestedAmount();

                        System.out.println("\n--- Eligibility Check Assessment ---");
                        if (c.getCustomerAge() < 21) {
                            System.out.println("Ineligible: Customer must be at least 21 years old (Current age: " + c.getCustomerAge() + ").");
                        } else if (c.getMonthlyIncome() <= 0) {
                            System.out.println("Ineligible: Customer monthly income must be positive.");
                        } else if (g.getMonthlyIncome() <= 0) {
                            System.out.println("Ineligible: Guarantor monthly income must be positive.");
                        } else if (amount <= 0 || amount > p.getMaximumLoanAmount()) {
                            System.out.println("Ineligible: Requested amount must be > 0 and within product maximum (" + p.getMaximumLoanAmount() + ").");
                        } else if (amount > (12 * c.getMonthlyIncome())) {
                            System.out.println("Ineligible: Requested amount cannot exceed 12x customer monthly income (" + (12 * c.getMonthlyIncome()) + ").");
                        } else if (g.getMonthlyIncome() < (0.30 * c.getMonthlyIncome())) {
                            System.out.println("Ineligible: Guarantor income must be at least 30% of customer income (" + (0.30 * c.getMonthlyIncome()) + ").");
                        } else if (p.getInterestRate() <= 0 || p.getInterestRate() > 30.0) {
                            System.out.println("Ineligible: Product interest rate must be between 0% and 30%.");
                        } else if (p.getMaximumRepaymentMonths() < 1 || p.getMaximumRepaymentMonths() > 120) {
                            System.out.println("Ineligible: Repayment period must be between 1 and 120 months.");
                        } else {
                            System.out.println("Eligible: This application meets all eligibility requirements.");
                        }
                    }
                    break;

                // Approve / Reject Loan Application
                case 8:
                    if (loanApplications == null) {
                        System.out.println("No loan applications submitted yet!");
                        break;
                    }

                    int decAppId = 0;
                    do {
                        try {
                            System.out.println("Enter application ID to make decision on:");
                            decAppId = Integer.parseInt(input.nextLine());
                            if (decAppId < 1) {
                                System.out.println("Application ID cannot be less than 1");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a numeric application ID");
                        }
                    } while (decAppId < 1);

                    int targetIdx = -1;
                    for (int i = 0; i < loanApplications.length; i++) {
                        if (loanApplications[i] != null && loanApplications[i].getApplicationId() == decAppId) {
                            targetIdx = i;
                            break;
                        }
                    }

                    if (targetIdx == -1) {
                        System.out.println("No application found with ID: " + decAppId);
                        break;
                    }

                    // Only Pending applications may change status
                    if (!applicationStatuses[targetIdx].equalsIgnoreCase("Pending")) {
                        System.out.println("Rejection: Only 'Pending' applications can change status. Current status: " + applicationStatuses[targetIdx]);
                        break;
                    }

                    LoanApplication targetApp = loanApplications[targetIdx];
                    System.out.println("Choose decision: (1 = Approve, 2 = Reject)");
                    String decChoice = input.nextLine().trim();

                    if (decChoice.equals("1")) {
                        // Validate eligibility before approving
                        Customer c = targetApp.getCustomer();
                        Guarantor g = targetApp.getGuarantor();
                        LoanProduct p = targetApp.getLoanProduct();
                        double amount = targetApp.getRequestedAmount();

                        boolean isEligible = true;
                        if (c.getCustomerAge() < 21) {
                            System.out.println("Cannot approve: Customer age is below 21.");
                            isEligible = false;
                        } else if (c.getMonthlyIncome() <= 0) {
                            System.out.println("Cannot approve: Customer monthly income is not positive.");
                            isEligible = false;
                        } else if (g.getMonthlyIncome() <= 0) {
                            System.out.println("Cannot approve: Guarantor monthly income is not positive.");
                            isEligible = false;
                        } else if (amount <= 0 || amount > p.getMaximumLoanAmount()) {
                            System.out.println("Cannot approve: Requested amount exceeds product maximum.");
                            isEligible = false;
                        } else if (amount > (12 * c.getMonthlyIncome())) {
                            System.out.println("Cannot approve: Amount exceeds 12x customer monthly income.");
                            isEligible = false;
                        } else if (g.getMonthlyIncome() < (0.30 * c.getMonthlyIncome())) {
                            System.out.println("Cannot approve: Guarantor income is under 30% of customer income.");
                            isEligible = false;
                        } else if (p.getInterestRate() <= 0 || p.getInterestRate() > 30.0) {
                            System.out.println("Cannot approve: Product interest rate is outside valid bounds (0 - 30%).");
                            isEligible = false;
                        } else if (p.getMaximumRepaymentMonths() < 1 || p.getMaximumRepaymentMonths() > 120) {
                            System.out.println("Cannot approve: Repayment period outside 1 - 120 months.");
                            isEligible = false;
                        }

                        if (isEligible) {
                            applicationStatuses[targetIdx] = "Approved";
                            System.out.println("Application ID " + decAppId + " has been Approved successfully!");
                        } else {
                            System.out.println("Rejection: Ineligible application cannot be approved.");
                        }
                    } else if (decChoice.equals("2")) {
                        applicationStatuses[targetIdx] = "Rejected";
                        System.out.println("Application ID " + decAppId + " has been Rejected.");
                    } else {
                        System.out.println("Invalid selection. Returning to menu.");
                    }
                    break;

                // Record Loan Repayment
                case 9:
                    if (loanApplications == null) {
                        System.out.println("No loan applications exist!");
                        break;
                    }
                    if (loanOfficers == null) {
                        System.out.println("No loan officers registered to process repayments!");
                        break;
                    }

                    int payAppId = 0;
                    do {
                        try {
                            System.out.println("Enter application ID to record repayment for:");
                            payAppId = Integer.parseInt(input.nextLine());
                            if (payAppId < 1) {
                                System.out.println("Application ID cannot be less than 1");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a numeric application ID");
                        }
                    } while (payAppId < 1);

                    int appPayIdx = -1;
                    for (int i = 0; i < loanApplications.length; i++) {
                        if (loanApplications[i] != null && loanApplications[i].getApplicationId() == payAppId) {
                            appPayIdx = i;
                            break;
                        }
                    }

                    if (appPayIdx == -1) {
                        System.out.println("No application found with ID: " + payAppId);
                        break;
                    }

                    // Only Approved applications can receive repayments
                    if (!applicationStatuses[appPayIdx].equalsIgnoreCase("Approved")) {
                        System.out.println("Rejection: Repayments can only be recorded for 'Approved' loans. Current status: " + applicationStatuses[appPayIdx]);
                        break;
                    }

                    LoanApplication payApp = loanApplications[appPayIdx];
                    // Calculate total repayable using calculateRepayable(principal)
                    double totalRepayable = payApp.getLoanProduct().calculateRepayable(payApp.getRequestedAmount());

                    double totalRepaid = 0.0;
                    if (loanRepayments != null) {
                        for (int r = 0; r < loanRepayments.length; r++) {
                            if (loanRepayments[r] != null && loanRepayments[r].getLoanApplication().getApplicationId() == payAppId) {
                                totalRepaid += loanRepayments[r].getRepaymentAmount();
                            }
                        }
                    }

                    double balance = totalRepayable - totalRepaid;
                    if (balance <= 0.001) {
                        System.out.println("Rejection: This loan is already fully paid!");
                        break;
                    }

                    System.out.printf("Total Repayable: %.2f | Total Repaid: %.2f | Outstanding Balance: %.2f\n",
                            totalRepayable, totalRepaid, balance);

                    // Expand repayments array
                    int prevRepCount = (loanRepayments == null) ? 0 : loanRepayments.length;
                    LoanRepayment[] updatedRepayments = new LoanRepayment[prevRepCount + 1];
                    for (int oldIdx = 0; oldIdx < prevRepCount; oldIdx++) {
                        updatedRepayments[oldIdx] = loanRepayments[oldIdx];
                    }
                    loanRepayments = updatedRepayments;

                    // Repayment ID validation and uniqueness
                    int repaymentId = 0;
                    do {
                        try {
                            System.out.println("Enter repayment ID:");
                            repaymentId = Integer.parseInt(input.nextLine());
                            if (repaymentId < 1) {
                                System.out.println("Repayment ID cannot be less than 1");
                                continue;
                            }

                            boolean isDuplicate = false;
                            for (int k = 0; k < prevRepCount; k++) {
                                if (loanRepayments[k] != null && loanRepayments[k].getRepaymentId() == repaymentId) {
                                    isDuplicate = true;
                                    break;
                                }
                            }
                            if (isDuplicate) {
                                System.out.println("Repayment ID already in use. Please enter a unique repayment ID:");
                                repaymentId = 0;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a numeric ID");
                        }
                    } while (repaymentId < 1);

                    // Repayment amount validation against remaining balance & positive value
                    double payAmount = 0.0;
                    do {
                        try {
                            System.out.println("Enter repayment amount:");
                            payAmount = Double.parseDouble(input.nextLine());
                            if (payAmount <= 0) {
                                System.out.println("Repayment amount must be greater than 0");
                            } else if (payAmount > balance) {
                                System.out.printf("Rejection: Overpayment not allowed. Amount (%.2f) exceeds balance (%.2f).\n", payAmount, balance);
                                payAmount = 0.0;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a valid decimal number");
                        }
                    } while (payAmount <= 0);

                    // Repayment Date
                    String repDate = "";
                    do {
                        System.out.println("Enter repayment date (e.g. 2026-10-22):");
                        repDate = input.nextLine().trim();
                        if (repDate.isEmpty()) {
                            System.out.println("Repayment date cannot be empty. Please enter repayment date:");
                        }
                    } while (repDate.isEmpty());

                    // Select Processing Officer
                    LoanOfficer processingOfficer = null;
                    do {
                        try {
                            System.out.println("Enter loan officer ID processing this payment:");
                            int offId = Integer.parseInt(input.nextLine());
                            for (int j = 0; j < loanOfficers.length; j++) {
                                if (loanOfficers[j] != null && loanOfficers[j].getOfficerId() == offId) {
                                    processingOfficer = loanOfficers[j];
                                    break;
                                }
                            }
                            if (processingOfficer == null) {
                                System.out.println("Loan officer not found with ID: " + offId + ". Please try again.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: please enter a numeric officer ID");
                        }
                    } while (processingOfficer == null);

                    loanRepayments[prevRepCount] = new LoanRepayment(repaymentId, payApp, payAmount, repDate, processingOfficer);
                    System.out.printf("Repayment of %.2f successfully recorded! Remaining balance: %.2f\n",
                            payAmount, (balance - payAmount));
                    break;

                // View Loan Summary / Records
                case 10:
                    if (loanApplications == null) {
                        System.out.println("No loan applications registered yet!");
                        break;
                    }

                    System.out.println("\n==========================================================================================");
                    System.out.println("                                LOAN SUMMARY RECORDS                                      ");
                    System.out.println("==========================================================================================");
                    System.out.printf("%-6s | %-16s | %-15s | %-10s | %-12s | %-12s | %-12s\n",
                            "AppID", "Customer", "Product", "Status", "Total Due", "Total Paid", "Balance");
                    System.out.println("------------------------------------------------------------------------------------------");

                    for (int i = 0; i < loanApplications.length; i++) {
                        if (loanApplications[i] != null) {
                            LoanApplication app = loanApplications[i];
                            String status = applicationStatuses[i];

                            // Overloaded method call: calculateRepayable(principal, annualRate, months)
                            double totalRepay = app.getLoanProduct().calculateRepayable(
                                    app.getRequestedAmount(),
                                    app.getLoanProduct().getInterestRate(),
                                    app.getLoanProduct().getMaximumRepaymentMonths()
                            );

                            double totalPaid = 0.0;
                            if (loanRepayments != null) {
                                for (int r = 0; r < loanRepayments.length; r++) {
                                    if (loanRepayments[r] != null && loanRepayments[r].getLoanApplication().getApplicationId() == app.getApplicationId()) {
                                        totalPaid += loanRepayments[r].getRepaymentAmount();
                                    }
                                }
                            }

                            double outstandingBalance = totalRepay - totalPaid;

                            System.out.printf("%-6d | %-16s | %-15s | %-10s | %-12.2f | %-12.2f | %-12.2f\n",
                                    app.getApplicationId(),
                                    app.getCustomer().getCustomerName(),
                                    app.getLoanProduct().getProductName(),
                                    status,
                                    totalRepay,
                                    totalPaid,
                                    (status.equalsIgnoreCase("Approved") ? outstandingBalance : 0.0));
                        }
                    }
                    System.out.println("==========================================================================================");
                    break;

                // Exit
                case 0:
                    System.out.println("Thank you for using the Loan Application Management System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice: please select an option between 0 and 10");
                    break;
            }
        }
        input.close();
    }
}