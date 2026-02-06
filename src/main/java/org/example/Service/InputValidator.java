package org.example.Service;

public class InputValidator {

    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }

    public static boolean isValidAge(int age) {
        return age > 0 && age <= 18;
    }

    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty() && name.matches("[a-zA-Z\\s]+");
    }

    public static boolean hasSufficientBalance(double balance, double withdrawAmount) {
        return balance >= withdrawAmount;
    }
}