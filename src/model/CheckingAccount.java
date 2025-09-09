package model;

import java.util.*;

public class CheckingAccount extends Account {
    public static final int FREE_TRANSACTIONS_PER_MONTH = 2;
    public static final double TRANSACTION_FEE = 10;
    public static final double MAX_OVERDRAFT = 5000;

    private int transactionsThisMonth = 0;
    private double totalFeesCharged = 0;

    public CheckingAccount(String accountNumber, Customer owner) {
        super(accountNumber, owner);
        this.transactionsThisMonth = 0;
    }

    private double feeForThisTransaction() {
        if (transactionsThisMonth > FREE_TRANSACTIONS_PER_MONTH) {
            totalFeesCharged += TRANSACTION_FEE;
            return TRANSACTION_FEE;
        }
        return 0;
    }

    @Override
    public void makeDeposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        double fee = feeForThisTransaction();
        balance += amount - fee;
        transactions.add(new Transaction(UUID.randomUUID().toString().substring(0, 8) + "-in", amount, "credit",
                "Deposit", balance, fee));
    }

    @Override
    public void makeWithdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        double fee = feeForThisTransaction();
        double newBalance = balance - amount - fee;
        if (newBalance < -MAX_OVERDRAFT) {
            System.out.println("Insufficient funds for withdrawal including overdraft limit.");
            System.out.println("Current Balance: " + balance + ", Attempted Withdrawal: " + amount + ", Fee: " + fee
                    + ", Overdraft Limit: " + MAX_OVERDRAFT);
            return;
        }
        balance = newBalance;
        transactions.add(new Transaction(UUID.randomUUID().toString().substring(0, 8) + "-out", amount, "debit",
                "Withdrawal", balance, fee));
    }

    public double getTotalFeesCharged() {
        return totalFeesCharged;
    }

    public void resetMonthlyTransactionCount() {
        transactionsThisMonth = 0;
    }

    public int getTransactionsThisMonth() {
        return transactionsThisMonth;
    }

    public double calculateTax() {
        if (balance >= 20000) {
            return (balance * 2.5) / 100;
        }
        return 0.0;

    }

    public double deductTax() {
        double tax = calculateTax();
        if (tax > 0) {
            balance -= tax;
            transactions.add(new Transaction(UUID.randomUUID().toString().substring(0, 8) + "-out", tax, "debit",
                    "Tax Deducted", balance, 0.0));
            System.out.println("Tax of " + tax + " has been deducted. New balance: " + balance);
        } else {
            System.out.println("No tax due.");
        }
        return tax;
    }

    @Override
    public void displayAllDeductions() {
        System.out.println(
                "Deductions (fees) for Checking Account " + accountNumber + ": Total fees = PKR " + totalFeesCharged);
        super.displayAllDeductions();
    }
}