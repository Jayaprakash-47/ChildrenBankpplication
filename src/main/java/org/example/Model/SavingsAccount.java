package org.example.Model;

public class SavingsAccount extends Account {
    private static final double DEFAULT_INTEREST_RATE = 5.0; // 5% annual interest

    public SavingsAccount(Customer customer, double initialDeposit) {
        super(customer, initialDeposit);
        this.interestRate = DEFAULT_INTEREST_RATE;
    }

    @Override
    public double calculateInterest(int months) {
        // Simple Interest: (Principal × Rate × Time) / 100
        // Time is in years, so months/12
        double timeInYears = months / 12.0;
        return (balance * interestRate * timeInYears) / 100;
    }

    public void applyInterest(int months) {
        double interest = calculateInterest(months);
        balance += interest;
        transactions.add(new Transaction(TransactionType.INTEREST, interest, balance));
        System.out.println("✅ Interest of $" + String.format("%.2f", interest) + " applied to account.");
    }
}