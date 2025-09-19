package com.BankTransactionHistorycontroller;

import java.util.Scanner;

import com.BankTransactionHistory.dao.BankAccount;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount("1234567890", "John Doe");

        int choice;
        do {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Mini Statement");
            System.out.println("4. Full Statement");
            System.out.println("5. Show Balance");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    System.out.print("Enter number of recent transactions: ");
                    int n = sc.nextInt();
                    account.getMiniStatement(n);
                    break;
                case 4:
                    account.getFullStatement();
                    break;
                case 5:
                    System.out.println("💰 Current Balance: " + account.getBalance());
                    break;
                case 6:
                    System.out.println("👋 Exiting... Thank you!");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}

