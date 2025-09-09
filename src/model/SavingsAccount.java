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

    public double applyInterest() {
        double interest = balance * (interestRate / 100);
        balance += interest;
        transactions.add(new Transaction(UUID.randomUUID().toString().substring(0, 8) + "-in", interest, "credit",
                "Interest Applied", balance, 0.0));
        System.out.println("Interest of " + interest + " has been applied. New balance: " + balance);
        return interest;
    }

    public double calculateZakat() {
        if (balance >= 20000) {
            return (balance * 2.5) / 100;
        }
        return 0.0;

    }

    public void deductZakat() {
        double zakat = calculateZakat();
        if (zakat > 0) {
            balance -= zakat;
            transactions.add(new Transaction(UUID.randomUUID().toString().substring(0, 8) + "-out", zakat, "debit",
                    "Zakat Deducted", balance, 0.0));
            System.out.println("Zakat of " + zakat + " has been deducted. New balance: " + balance);
        } else {
            System.out.println("No Zakat due.");
        }
    }

    @Override
    public void makeDeposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        transactions.add(new Transaction(UUID.randomUUID().toString().substring(0, 8) + "-in", amount, "credit",
                "Deposit", balance, 0.0));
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
            System.out.println("Current Balance: " + balance + ", Attempted Withdrawal: " + amount);
            return;
        }
        balance -= amount;
        transactions.add(new Transaction(UUID.randomUUID().toString().substring(0, 8) + "-out", amount, "debit",
                "Withdrawal", balance, 0.0));
        System.out.println("Withdrew: " + amount + ", New Balance: " + balance);
    }

}
