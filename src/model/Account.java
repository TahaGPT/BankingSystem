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

    public void checkBalance() {
        System.out.println("Name : " + owner.getName() + ", Balance : " + balance);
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
        System.out.println("========================================");
        System.out.println(owner);
        System.out.println("\n=== Statement for " + owner.getName() + " (Account " + accountNumber + ") ===");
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

    public void displayAllDeductions() {
        System.out.println("Deductions for account " + accountNumber + ":");
        for (Transaction t : transactions) {
            if (t.getType() == "debit") {
                System.out.println(t);
            }
        }
    }

    public void transferAmount(Account destinationAccount, double amount) {
        if (amount <= 0) {
            System.out.println("Transfer amount must be positive");
            return;
        }
        if (amount > this.balance) {
            System.out.println("Insufficient funds for transfer");
            return;
        }

        this.makeWithdrawal(amount);
        destinationAccount.makeDeposit(amount);

        String transferId = UUID.randomUUID().toString().substring(0, 8);

        Transaction senderTransaction = new Transaction(
                transferId + "-out",
                amount,
                "debit",
                "Transfer to account " + destinationAccount.getAccountNumber(),
                this.balance,
                0.0);
        this.transactions.add(senderTransaction);

        Transaction receiverTransaction = new Transaction(
                transferId + "-in",
                amount,
                "credit",
                "Transfer from account " + this.accountNumber,
                destinationAccount.getBalance(),
                0.0);
        destinationAccount.getTransactions().add(receiverTransaction);
    }

    public abstract void makeDeposit(double amount);

    public abstract void makeWithdrawal(double amount);

}
