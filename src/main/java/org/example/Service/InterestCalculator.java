package org.example.Service;

public class InterestCalculator {

    // Calculate simple interest
    public static double calculateSimpleInterest(double principal, double rate, double time) {
        return (principal * rate * time) / 100;
    }

    // Calculate compound interest
    public static double calculateCompoundInterest(double principal, double rate, double time, int frequency) {
        // A = P(1 + r/n)^(nt)
        // frequency: number of times interest is compounded per year
        return principal * Math.pow(1 + (rate / (100 * frequency)), frequency * time) - principal;
    }

    // Calculate monthly interest
    public static double calculateMonthlyInterest(double principal, double annualRate, int months) {
        double timeInYears = months / 12.0;
        return calculateSimpleInterest(principal, annualRate, timeInYears);
    }
}
