package com.atm;

import java.util.ArrayList;

public class Account {

    private int pin = 1234;   // Default PIN
    private double balance = 10000;  // Initial Balance
    private ArrayList<String> transactionHistory = new ArrayList<>();

    // Validate PIN
    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    // Check Balance
    public double getBalance() {
        return balance;
    }

    // Deposit
    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: ₹" + amount);
    }

    // Withdraw
    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: ₹" + amount);
            return true;
        } else {
            return false;
        }
    }

    // Mini Statement
    public void showTransactions() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            System.out.println("Transaction History:");
            for (String t : transactionHistory) {
                System.out.println(t);
            }
        }
    }
}