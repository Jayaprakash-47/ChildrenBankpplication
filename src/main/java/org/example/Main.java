package org.example;

import org.example.Model.*;
import org.example.Service.*;
import java.util.*;

public class Main {
    private static Bank bank = new Bank("KidsBank");
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   WELCOME TO CHILDREN'S BANK APP");
        System.out.println("========================================\n");

        boolean exit = false;
        while (!exit) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    viewTransactionHistory();
                    break;
                case 6:
                    calculateInterest();
                    break;
                case 7:
                    viewAllAccounts();
                    break;
                case 8:
                    exit = true;
                    System.out.println("\nThank you for using Children's Bank App!");
                    System.out.println("Goodbye! 👋");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please try again.\n");
            }
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Create New Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Balance");
        System.out.println("5. View Transaction History");
        System.out.println("6. Calculate Interest");
        System.out.println("7. View All Accounts");
        System.out.println("8. Exit");
        System.out.println("===============================");
    }

    private static void createAccount() {
        System.out.println("\n--- Create New Account ---");
        System.out.print("Enter child's name: ");
        String name = scanner.nextLine();

        int age = getIntInput("Enter child's age: ");

        System.out.print("Enter parent/guardian name: ");
        String guardianName = scanner.nextLine();

        double initialDeposit = getDoubleInput("Enter initial deposit amount: $");

        Account account = bank.createAccount(name, age, guardianName, initialDeposit);

        System.out.println("\n✅ Account created successfully!");
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getCustomer().getName());
        System.out.println("Initial Balance: $" + account.getBalance());
    }

    private static void deposit() {
        System.out.println("\n--- Deposit Money ---");
        int accountNumber = getIntInput("Enter account number: ");

        Account account = bank.findAccount(accountNumber);
        if (account == null) {
            System.out.println("❌ Account not found!");
            return;
        }

        double amount = getDoubleInput("Enter deposit amount: $");

        if (bank.deposit(accountNumber, amount)) {
            System.out.println("✅ Deposit successful!");
            System.out.println("New Balance: $" + account.getBalance());
        } else {
            System.out.println("❌ Deposit failed!");
        }
    }

    private static void withdraw() {
        System.out.println("\n--- Withdraw Money ---");
        int accountNumber = getIntInput("Enter account number: ");

        Account account = bank.findAccount(accountNumber);
        if (account == null) {
            System.out.println("❌ Account not found!");
            return;
        }

        double amount = getDoubleInput("Enter withdrawal amount: $");

        if (bank.withdraw(accountNumber, amount)) {
            System.out.println("✅ Withdrawal successful!");
            System.out.println("New Balance: $" + account.getBalance());
        } else {
            System.out.println("❌ Withdrawal failed! Check balance or amount.");
        }
    }

    private static void checkBalance() {
        System.out.println("\n--- Check Balance ---");
        int accountNumber = getIntInput("Enter account number: ");

        Account account = bank.findAccount(accountNumber);
        if (account == null) {
            System.out.println("❌ Account not found!");
            return;
        }

        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getCustomer().getName());
        System.out.println("Age: " + account.getCustomer().getAge());
        System.out.println("Guardian: " + account.getCustomer().getGuardianName());
        System.out.println("Current Balance: $" + String.format("%.2f", account.getBalance()));
        System.out.println("Interest Rate: " + account.getInterestRate() + "%");
    }

    private static void viewTransactionHistory() {
        System.out.println("\n--- Transaction History ---");
        int accountNumber = getIntInput("Enter account number: ");

        Account account = bank.findAccount(accountNumber);
        if (account == null) {
            System.out.println("❌ Account not found!");
            return;
        }

        account.displayTransactionHistory();
    }

    private static void calculateInterest() {
        System.out.println("\n--- Calculate Interest ---");
        int accountNumber = getIntInput("Enter account number: ");

        Account account = bank.findAccount(accountNumber);
        if (account == null) {
            System.out.println("❌ Account not found!");
            return;
        }

        int months = getIntInput("Enter number of months: ");
        double interest = account.calculateInterest(months);

        System.out.println("\n💰 Interest Calculation:");
        System.out.println("Current Balance: $" + String.format("%.2f", account.getBalance()));
        System.out.println("Interest Rate: " + account.getInterestRate() + "% per year");
        System.out.println("Time Period: " + months + " months");
        System.out.println("Interest Earned: $" + String.format("%.2f", interest));
        System.out.println("Total Amount: $" + String.format("%.2f", (account.getBalance() + interest)));
    }

    private static void viewAllAccounts() {
        System.out.println("\n--- All Accounts ---");
        bank.displayAllAccounts();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                if (value < 0) {
                    System.out.println("❌ Amount cannot be negative.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid amount.");
            }
        }
    }
}