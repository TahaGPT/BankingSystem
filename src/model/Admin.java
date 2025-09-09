package model;

import java.util.ArrayList;

public class Admin {

    String OwnerName;
    String BankName;
    ArrayList<Customer> customers = new ArrayList<>();
    int numCustomers = 0;
    int numSavingsAccounts = 0;
    int numCheckingAccounts = 0;
    int tSA = 0;
    int tCA = 0;

    public Admin(String o, String b) {
        this.OwnerName = o;
        this.BankName = b;
    }

    public double getInterestRate() {
        if (numSavingsAccounts > 0) {
            for (Customer cust : customers) {
                if (cust.hasSavings()) {
                    cust.getSavingsAccount().getInterestRate();
                }
            }
        }
        return 0.0;
    }

    public void setInterestRate(double rate) {
        if (numSavingsAccounts > 0) {
            for (Customer cust : customers) {
                if (cust.hasSavings()) {
                    cust.getSavingsAccount().setInterestRate(rate);
                }
            }
        }
    }

    public int getSavingsAccount() {
        return numSavingsAccounts;
    }

    public int getCheckingAccount() {
        return numCheckingAccounts;
    }

    public Customer createCustomer(String name, String address, String phone) {
        String cid = "c" + String.format("%03d", ++numCustomers);
        Customer c = new Customer(cid, name, address, phone);
        customers.add(c);
        return c;
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    public SavingsAccount createSavingsAccount(Customer c) {
        if (c.hasSavings()) {
            System.out.println("Customer already has a savings account.");
            System.out.println("Saving Account Number : " + c.getSavingsAccount().accountNumber);
            return null;
        }
        String accNum = "s" + String.format("%03d", ++numSavingsAccounts);
        tSA++;
        SavingsAccount sa = new SavingsAccount(accNum, c);
        c.setSavingsAccount(sa);
        return sa;
    }

    public CheckingAccount createCheckingAccount(Customer c) {
        if (c.hasChecking()) {
            System.out.println("Customer already has a checking account.");
            System.out.println("Checking Account Number : " + c.getCheckingAccount().accountNumber);
            return null;
        }
        String accNum = "c" + String.format("%03d", ++numCheckingAccounts);
        tCA++;
        CheckingAccount ca = new CheckingAccount(accNum, c);
        c.setCheckingAccount(ca);
        return ca;
    }

    public void removeCustomer(Customer c) {
        customers.remove(c);
    }

    public void closeAccount(String accountNumber) {
        for (Customer cust : customers) {
            if (cust.hasSavings() && cust.getSavingsAccount().getAccountNumber().equals(accountNumber)) {
                cust.removeSavingsAccount();
                tSA--;
                System.out.println("Savings account " + accountNumber + " closed.");
                return;
            }
            if (cust.hasChecking() && cust.getCheckingAccount().getAccountNumber().equals(accountNumber)) {
                cust.removeCheckingAccount();
                tCA--;
                System.out.println("Checking account " + accountNumber + " closed.");
                return;
            }
        }
        System.out.println("Account number " + accountNumber + " not found.");
    }

    public Account findAccountByNumber(String accountNumber) {
        for (Customer cust : customers) {
            if (cust.hasSavings() && cust.getSavingsAccount().getAccountNumber().equals(accountNumber)) {
                return cust.getSavingsAccount();
            }
            if (cust.hasChecking() && cust.getCheckingAccount().getAccountNumber().equals(accountNumber)) {
                return cust.getCheckingAccount();
            }
        }
        System.out.println("Account number " + accountNumber + " not found.");
        return null;
    }

    public Customer findOwnerOfAccount(String accountNumber) {
        for (Customer cust : customers) {
            if (cust.hasSavings() && cust.getSavingsAccount().getAccountNumber().equals(accountNumber)) {
                return cust;
            }
            if (cust.hasChecking() && cust.getCheckingAccount().getAccountNumber().equals(accountNumber)) {
                return cust;
            }
        }
        System.out.println("Account number " + accountNumber + " not found.");
        return null;
    }

    public double deductZakat() {
        double totalZakat = 0.0;
        for (Customer cust : customers) {
            if (cust.hasSavings()) {
                double zakat = cust.getSavingsAccount().calculateZakat();
                if (zakat > 0) {
                    cust.getSavingsAccount().deductZakat();
                    totalZakat += zakat;
                }
            }
        }
        return totalZakat;
    }

    public double applyInterestToAllSavings() {
        double totalInterest = 0.0;
        for (Customer cust : customers) {
            if (cust.hasSavings()) {
                totalInterest += cust.getSavingsAccount().applyInterest();
            }
        }
        return totalInterest;
    }

    public double deductTax() {
        double totalTax = 0.0;
        for (Customer cust : customers) {
            if (cust.hasChecking()) {
                totalTax += cust.getCheckingAccount().getTotalFeesCharged();
            }
        }
        return totalTax;
    }

    public void displayAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        for (Customer c : customers) {
            System.out.println(c);
            System.out.println("-------------------------");
        }
    }

    public void display() {
        System.out.println("Bank Name: " + BankName);
        System.out.println("Owner Name: " + OwnerName);
        System.out.println("Total Customers: " + numCustomers);
        System.out.println("Total Savings Accounts: " + tSA);
        System.out.println("Total Checking Accounts: " + tCA);
        for (Customer c : customers) {
            if (c.hasSavings()) {
                System.out.println("Customer ID: " + c.getCustomerId() + ", Name: " + c.getName()
                        + ", Savings Account: " + c.getSavingsAccount().getAccountNumber() + ", Balance: "
                        + c.getSavingsAccount().getBalance());
            }
            if (c.hasChecking()) {
                System.out.println("Customer ID: " + c.getCustomerId() + ", Name: " + c.getName()
                        + ", Checking Account: " + c.getCheckingAccount().getAccountNumber() + ", Balance: "
                        + c.getCheckingAccount().getBalance());
            }
            System.out.println("-------------------------");
        }
    }

    public void displayAllDeductions() {
        for (Customer cust : customers) {
            if (cust.hasChecking()) {
                cust.getCheckingAccount().checkInfo();
                cust.getCheckingAccount().displayAllDeductions();
            }
            if (cust.hasSavings()) {
                cust.getSavingsAccount().checkInfo();
                cust.getSavingsAccount().displayAllDeductions();
            }
        }
    }

    public Customer findCustomerById(Customer c) {
        for (Customer cust : customers) {
            if (cust.getCustomerId().equals(c.getCustomerId())) {
                return cust;
            }
        }
        return null;
    }
}
