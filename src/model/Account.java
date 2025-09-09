package model;

import java.time.LocalDateTime;
import java.util.*;

public abstract class Account {
    protected String accountNumber;
    protected double balance;
    protected Customer owner;
    protected final LocalDateTime createdAt;
    protected ArrayList<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber, Customer owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = 0.0;
        this.createdAt = LocalDateTime.now();
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void checkInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Created At: " + createdAt);
    }

    public void printStatement() {
        System.out.println("\n=== Statement for " + owner.getName() + " (Account " + accountNumber + ") ===");
        System.out.println(owner);
        System.out.println("Created: " + createdAt);
        if (transactions.isEmpty())
            System.out.println("(No transactions yet)");
        else
            for (Transaction t : transactions) {
                System.out.println(t);
            }
        System.out.println("=== End of Statement ===\n");
        System.out.println("Current Balance: " + balance + "\n");
    }

    public double calculateZakat() {
        if (balance >= 20000) {
            return (balance * 2.5) / 100;
        }
        return 0.0;

    }

    public void displayAllDeductions() {
        System.out.println("Deductions for account " + accountNumber + ":");
        for (Transaction t : transactions) {
            if (t.getType() == "debit") {
                System.out.println(t);
            }
        }
    }

    public abstract void makeDeposit(double amount);

    public abstract void makeWithdrawal(double amount);

}
