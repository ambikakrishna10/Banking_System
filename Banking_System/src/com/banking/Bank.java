package com.banking;

import java.util.ArrayList;

public class Bank {

    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public void addAccount(BankAccount account) {

        accounts.add(account);

        System.out.println("Account created successfully.");
    }

    public BankAccount findAccount(int accountNumber) {

        for (BankAccount account : accounts) {

            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    public void displayAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        for (BankAccount account : accounts) {

            System.out.println("----------------------------");

            account.displayBalance();

            if (account instanceof SavingsAccount) {
                System.out.println("Account Type : Savings Account");
            }
            else if (account instanceof CurrentAccount) {
                System.out.println("Account Type : Current Account");
            }
        }

        System.out.println("----------------------------");
    }

    public void deposit(int accountNumber, double amount) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.deposit(amount);
        }
        else {
            System.out.println("Account not found.");
        }
    }

    public void deposit(int accountNumber, double amount, String description) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.deposit(amount, description);
        }
        else {
            System.out.println("Account not found.");
        }
    }

    public void withdraw(int accountNumber, double amount) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.withdraw(amount);
        }
        else {
            System.out.println("Account not found.");
        }
    }

    public void balanceEnquiry(int accountNumber) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.displayBalance();
        }
        else {
            System.out.println("Account not found.");
        }
    }
}