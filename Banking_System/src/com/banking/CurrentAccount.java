package com.banking;

public class CurrentAccount extends BankAccount {

    private double overdraftLimit = 5000;

    public CurrentAccount(int accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount.");
        }
        else if (amount <= balance + overdraftLimit) {

            balance -= amount;

            System.out.println("Withdrawal successful.");
            System.out.println("Current Balance : " + balance);

        }
        else {
            System.out.println("Overdraft limit exceeded.");
        }
    }
}