package org.example.Service;

import org.example.Model.Account;
import org.example.Model.Customer;
import org.example.Model.SavingsAccount;
import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String bankName;
    private List<Account> accounts;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new ArrayList<>();
    }

    public Account createAccount(String customerName, int age, String guardianName, double initialDeposit) {
        if (age > 18) {
            System.out.println("⚠️ This is a children's bank. Age must be 18 or below.");
            System.out.println("Creating account anyway...");
        }

        Customer customer = new Customer(customerName, age, guardianName);
        Account account = new SavingsAccount(customer, initialDeposit);
        accounts.add(account);

        return account;
    }

    public Account findAccount(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }

    public boolean deposit(int accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            return account.deposit(amount);
        }
        return false;
    }

    public boolean withdraw(int accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            return account.withdraw(amount);
        }
        return false;
    }

    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found in the bank.");
            return;
        }

        System.out.println("\n" + "=".repeat(90));
        System.out.println("Bank: " + bankName);
        System.out.println("Total Accounts: " + accounts.size());
        System.out.println("=".repeat(90));

        for (Account account : accounts) {
            System.out.println(account);
        }
        System.out.println("=".repeat(90));
    }

    public String getBankName() {
        return bankName;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public int getTotalAccounts() {
        return accounts.size();
    }

    public double getTotalDeposits() {
        double total = 0;
        for (Account account : accounts) {
            total += account.getBalance();
        }
        return total;
    }
}