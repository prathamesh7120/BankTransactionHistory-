package com.BankTransactionHistory.dao;

import com.BankTransactionHistory.Transaction;

import java.util.LinkedList;

public class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;
    private LinkedList<Transaction> transactions;
    private int nextTransactionId;

    public BankAccount(String accountNumber, String ownerName) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = 0.0;
        this.transactions = new LinkedList<>();
        this.nextTransactionId = 1;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid deposit amount.");
            return;
        }
        balance += amount;
        Transaction transaction = new Transaction(nextTransactionId++, "Deposit", amount, balance);
        transactions.addFirst(transaction);
        System.out.println("✅ Deposited: " + amount + " | New Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid withdrawal amount.");
            return;
        }
        if (amount > balance) {
            System.out.println("❌ Insufficient balance.");
            return;
        }
        balance -= amount;
        Transaction transaction = new Transaction(nextTransactionId++, "Withdrawal", amount, balance);
        transactions.addFirst(transaction);
        System.out.println("✅ Withdrawn: " + amount + " | New Balance: " + balance);
    }

    public void getMiniStatement(int n) {
        if (transactions.isEmpty()) {
            System.out.println("📭 No transactions yet.");
            return;
        }
        System.out.println("\n--- Mini Statement (Last " + n + " Transactions) ---");
        int count = 0;
        for (Transaction t : transactions) {
            if (count++ == n) break;
            System.out.println(t);
        }
    }

    public void getFullStatement() {
        if (transactions.isEmpty()) {
            System.out.println("📭 No transactions yet.");
            return;
        }
        System.out.println("\n--- Full Transaction History ---");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    public double getBalance() {
        return balance;
    }
}
