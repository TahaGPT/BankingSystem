package ui;

import java.util.*;

import model.*;

public class ConsoleUI {
    Scanner sc = new Scanner(System.in);
    Admin admin = new Admin("Taha", "UBL");

    public void start() {
        // System.out.println("Owner Name : ");
        // String name = sc.nextLine();
        // System.out.println("Bank Name : ");
        // String bankName = sc.nextLine();
        while (true) {
            System.out.println("\n=== Bank Admin Console ===");
            System.out.println("1) Open New Account");
            System.out.println("2) Close Account");
            System.out.println("3) Login to Account");
            System.out.println("4) Set Savings Interest Rate");
            System.out.println("5) Display All Accounts");
            System.out.println("6) Display All Accounts Deductions");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        openAccountFlow();
                        break;
                    case "2":
                        closeAccountFlow();
                        break;
                    case "3":
                        loginFlow();
                        break;
                    case "4":
                        setInterestFlow();
                        break;
                    case "5":
                        admin.display();
                        break;
                    case "6":
                        admin.displayAllDeductions();
                        break;
                    case "0":
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private void openAccountFlow() {
        System.out.println("--- Open Account ---");
        System.out.print("Customer name: ");
        String name = sc.nextLine().trim();
        System.out.print("Address: ");
        String address = sc.nextLine().trim();
        System.out.print("Phone: ");
        String phone = sc.nextLine().trim();
        Customer c = admin.createCustomer(name, address, phone);
        System.out.print("Create Savings account? (y/n): ");
        String sres = sc.nextLine().trim();
        if (sres.equalsIgnoreCase("y")) {
            SavingsAccount s = admin.createSavingsAccount(c);
            System.out.println("Savings created: " + s.getAccountNumber());
        }
        System.out.print("Create Checking account? (y/n): ");
        String cres = sc.nextLine().trim();
        if (cres.equalsIgnoreCase("y")) {
            CheckingAccount ch = admin.createCheckingAccount(c);
            System.out.println("Checking created: " + ch.getAccountNumber());
        }
    }

    private void closeAccountFlow() {
        System.out.print("Enter account number to close: ");
        String acc = sc.nextLine().trim();
        admin.closeAccount(acc);
    }

    private void loginFlow() {
        System.out.print("Enter account number to login: ");
        String acc = sc.nextLine().trim();
        Account a = admin.findAccountByNumber(acc);
        Customer owner = admin.findOwnerOfAccount(acc);
        if (owner == null)
            System.out.println("Owner not found (data inconsistency)");
        else
            accountSession(a, owner);
    }

    private void accountSession(Account a, Customer owner) {
        System.out.println("\n--- Account Menu (" + a.getAccountNumber() + ") ---");
        System.out.println("1) Check Balance");
        System.out.println("2) Deposit");
        System.out.println("3) Withdraw");
        System.out.println("4) Transfer");
        System.out.println("5) Print Statement");
        if (a instanceof SavingsAccount)
            System.out.println("6) Calculate Zakat");
        if (a instanceof SavingsAccount)
            System.out.println("7) Apply Interest");
        if (a instanceof CheckingAccount)
            System.out.println("8) Deduct Tax");
        System.out.println("9) Display Deductions");
        System.out.println("0) Logout");
        System.out.print("Choose: ");
        String ch = sc.nextLine().trim();

        switch (ch) {
            case "1":
                a.checkBalance();
                break;
            case "2":
                doDeposit(a);
                break;
            case "3":
                doWithdraw(a);
                break;
            case "4":
                doTransfer(a);
                break;
            case "5":
                a.printStatement();
                break;
            case "6":
                if (a instanceof SavingsAccount) {
                    double zak = ((SavingsAccount) a).calculateZakat();
                    ((SavingsAccount) a).deductZakat();
                    System.out.println("Zakat applied: " + zak);
                } else
                    System.out.println("Invalid");
                break;
            case "7":
                if (a instanceof SavingsAccount) {
                    double interest = ((SavingsAccount) a).applyInterest();
                    System.out.println("Interest applied: " + interest);
                } else
                    System.out.println("Invalid");
                break;
            case "8":
                if (a instanceof CheckingAccount) {
                    double tax = ((CheckingAccount) a).deductTax();
                    System.out.println("Tax deducted: " + tax);
                } else
                    System.out.println("Invalid");
                break;
            case "9":
                a.displayAllDeductions();
                break;
            case "0":
                return;
            default:
                System.out.println("Invalid choice");

        }
    }

    private void doDeposit(Account a) {
        System.out.print("Amount to deposit: ");
        double amt = sc.nextDouble();
        a.makeDeposit(amt);
        System.out.println("Deposit successful. New balance: " + a.getBalance());
    }

    private void doWithdraw(Account a) {
        System.out.print("Amount to withdraw: ");
        double amt = sc.nextDouble();
        a.makeWithdrawal(amt);
        System.out.println("Withdrawal successful. New balance: " + a.getBalance());
    }

    private void doTransfer(Account from) {
        System.out.print("Target account number: ");
        String toS = sc.nextLine().trim();
        System.out.print("Amount to transfer: ");
        double amt = sc.nextDouble();
        Account to = admin.findAccountByNumber(toS);
        if (to == null) {
            System.out.println("Target account not found.");
            return;
        }
        from.transferAmount(to, amt);
        System.out.println("Transfer successful.");
    }

    private void setInterestFlow() {
        if (admin.getSavingsAccount() == 0) {
            System.out.println("No savings accounts exist. Cannot set interest rate.");
            return;
        }
        System.out.print("Enter new savings interest rate (percent): ");
        double rate = sc.nextDouble();
        admin.setInterestRate(rate);
        System.out.println("Interest rate set to " + rate + "%");
    }
}
