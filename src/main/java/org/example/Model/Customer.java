package org.example.Model;

public class Customer {
    private String name;
    private int age;
    private String guardianName;
    private String customerId;
    private static int idCounter = 1000;

    public Customer(String name, int age, String guardianName) {
        this.name = name;
        this.age = age;
        this.guardianName = guardianName;
        this.customerId = "CUST" + (++idCounter);
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGuardianName() {
        return guardianName;
    }

    public String getCustomerId() {
        return customerId;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGuardianName(String guardianName) {
        this.guardianName = guardianName;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId='" + customerId + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", guardian='" + guardianName + '\'' +
                '}';
    }
}