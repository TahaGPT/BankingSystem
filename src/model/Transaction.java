package model;

import java.time.LocalDateTime;

public class Transaction {
    private final String transactionId;
    private final double amount;
    private final String type; // "credit" or "debit"
    private final String description;
    private final double remainingBalance;
    private final double fee;
    private final LocalDateTime timestamp;

    public Transaction(String transactionId, double amount, String type, String description, double remainingBalance, double fee) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.type = type;
        this.description = description;
        this.remainingBalance = remainingBalance;
        this.fee = fee;
        this.timestamp = java.time.LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public double getRemainingBalance() {
        return remainingBalance;
    }

    @Override
    public String toString() {
        return "Transaction : \n" +
                "       TransactionId='" + transactionId + "\',\n" +
                "       Amount=" + amount + ",\n" +
                "       Type='" + type + "\',\n" +
                "       Description='" + description + "\',\n" +
                "       RemainingBalance=" + remainingBalance + ",\n" +
                "       Timestamp=" + timestamp + ",\n" +
                "       Fee=" + fee + "\'\n";
    }
}
