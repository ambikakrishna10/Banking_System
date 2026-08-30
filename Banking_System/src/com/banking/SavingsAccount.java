package com.banking;

public class SavingsAccount extends BankAccount {

    private double minimumBalance = 1000;

    public SavingsAccount(int accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount.");
        }
        else if (balance - amount >= minimumBalance) {

            balance -= amount;

            System.out.println("Withdrawal successful.");
            System.out.println("Remaining Balance : " + balance);

        }
        else {
            System.out.println("Minimum balance of " + minimumBalance + " must be maintained.");
        }
    }
}