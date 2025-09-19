package com.BankTransactionHistory;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private int id;
    private String type; // Deposit / Withdrawal
    private double amount;
    private LocalDateTime timestamp;
    private double balanceAfter;

    public Transaction(int id, String type, double amount, double balanceAfter) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.balanceAfter = balanceAfter;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return "Transaction ID: " + id +
               " | Type: " + type +
               " | Amount: " + amount +
               " | Date: " + timestamp.format(formatter) +
               " | Balance After: " + balanceAfter;
    }
}
