package org.example;

public class BankAccount {
    private double balance;
    private String owner;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {

        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative!");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds!");
        }
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}
