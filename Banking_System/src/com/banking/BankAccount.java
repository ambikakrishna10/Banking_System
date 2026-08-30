package com.banking;

public abstract class BankAccount implements AccountOperations {

    private int accountNumber;
    private String accountHolder;
    protected double balance;

    public BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Method Overloading
    public void deposit(double amount) {
        deposit(amount, "Cash Deposit");
    }

    public void deposit(double amount, String description) {

        if (amount > 0) {
            balance += amount;

            System.out.println(description + " successful.");
            System.out.println("Current Balance : " + balance);

        } else {
            System.out.println("Invalid amount.");
        }
    }

    @Override
    public void displayBalance() {

        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Balance : " + balance);
    }

    public abstract void withdraw(double amount);
}