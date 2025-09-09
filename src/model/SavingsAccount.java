package model;

import java.util.*;

public class SavingsAccount extends Account {
    private static double interestRate; // Annual interest rate in percentage

    public SavingsAccount(String accountNumber, Customer owner) {
        super(accountNumber, owner);
        SavingsAccount.interestRate = 2.5; // default interest rate
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        SavingsAccount.interestRate = interestRate;
    }

    public void applyInterest() {
        double interest = balance * (interestRate / 100);
        balance += interest;
        transactions.add(new Transaction(UUID.randomUUID().toString(), interest, "credit", "Interest Applied", balance, 0.0));
    }

    @Override
    public void makeDeposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        transactions.add(new Transaction(UUID.randomUUID().toString(), amount, "credit", "Deposit", balance, 0.0));
        transactions.get(transactions.size() - 1).toString();
        System.out.println("Deposited: " + amount + ", New Balance: " + balance);
    }

    @Override
    public void makeWithdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds for withdrawal.");
            return;
        }
        balance -= amount;
        transactions.add(new Transaction(UUID.randomUUID().toString(), amount, "debit", "Withdrawal", balance, 0.0));
        System.out.println("Withdrew: " + amount + ", New Balance: " + balance);
    }

}
