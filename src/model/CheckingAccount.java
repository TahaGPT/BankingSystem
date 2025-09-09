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
        transactions.add(new Transaction(UUID.randomUUID().toString(), amount, "credit", "Deposit", balance, fee));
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
            return;
        }
        balance = newBalance;
        transactions.add(new Transaction(UUID.randomUUID().toString(), amount, "debit", "Withdrawal", balance, fee));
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

    @Override
    public void displayAllDeductions() {
        System.out.println(
                "Deductions (fees) for Checking Account " + accountNumber + ": Total fees = PKR " + totalFeesCharged);
        super.displayAllDeductions();
    }
}