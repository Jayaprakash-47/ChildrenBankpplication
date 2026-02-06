package org.example.Model;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    protected int accountNumber;
    protected Customer customer;
    protected double balance;
    protected List<Transaction> transactions;
    protected double interestRate;
    protected static int accountCounter = 10000;

    public Account(Customer customer, double initialDeposit) {
        this.accountNumber = ++accountCounter;
        this.customer = customer;
        this.balance = initialDeposit;
        this.transactions = new ArrayList<>();

        if (initialDeposit > 0) {
            transactions.add(new Transaction(TransactionType.DEPOSIT, initialDeposit, balance));
        }
    }

    // Abstract method to be implemented by subclasses
    public abstract double calculateInterest(int months);

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Deposit amount must be positive.");
            return false;
        }
        balance += amount;
        transactions.add(new Transaction(TransactionType.DEPOSIT, amount, balance));
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Withdrawal amount must be positive.");
            return false;
        }
        if (amount > balance) {
            System.out.println("❌ Insufficient balance!");
            return false;
        }
        balance -= amount;
        transactions.add(new Transaction(TransactionType.WITHDRAWAL, amount, balance));
        return true;
    }

    public void displayTransactionHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n" + "=".repeat(85));
        System.out.println("Transaction History for Account: " + accountNumber);
        System.out.println("Account Holder: " + customer.getName());
        System.out.println("=".repeat(85));
        System.out.printf("%-12s | %-12s | %-12s | %-12s | %s%n",
                "Trans. ID", "Type", "Amount", "Balance", "Timestamp");
        System.out.println("-".repeat(85));

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
        System.out.println("=".repeat(85));
    }

    // Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public double getInterestRate() {
        return interestRate;
    }

    @Override
    public String toString() {
        return String.format("Account #%-6d | %-20s | Age: %-3d | Balance: $%-10.2f | Guardian: %s",
                accountNumber, customer.getName(), customer.getAge(), balance, customer.getGuardianName());
    }
}