package com.banking;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        int choice;

        do {

            System.out.println("\n========== BANKING SYSTEM ==========");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Balance Enquiry");
            System.out.println("6. Display All Accounts");
            System.out.println("7. Exit");
            System.out.println("====================================");

            System.out.print("Enter your choice : ");
            choice = sc.nextInt();

            try {

                switch (choice) {

                case 1:

                    System.out.print("Enter Account Number : ");
                    int savingsNumber = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Account Holder Name : ");
                    String savingsName = sc.nextLine();

                    System.out.print("Enter Initial Balance : ");
                    double savingsBalance = sc.nextDouble();

                    SavingsAccount savingsAccount =
                            new SavingsAccount(
                                    savingsNumber,
                                    savingsName,
                                    savingsBalance
                            );

                    bank.addAccount(savingsAccount);

                    break;

                case 2:

                    System.out.print("Enter Account Number : ");
                    int currentNumber = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Account Holder Name : ");
                    String currentName = sc.nextLine();

                    System.out.print("Enter Initial Balance : ");
                    double currentBalance = sc.nextDouble();

                    CurrentAccount currentAccount =
                            new CurrentAccount(
                                    currentNumber,
                                    currentName,
                                    currentBalance
                            );

                    bank.addAccount(currentAccount);

                    break;

                case 3:

                    System.out.print("Enter Account Number : ");
                    int depositAccount = sc.nextInt();

                    System.out.print("Enter Deposit Amount : ");
                    double depositAmount = sc.nextDouble();

                    bank.deposit(depositAccount, depositAmount);

                    break;

                case 4:

                    System.out.print("Enter Account Number : ");
                    int withdrawAccount = sc.nextInt();

                    System.out.print("Enter Withdrawal Amount : ");
                    double withdrawAmount = sc.nextDouble();

                    bank.withdraw(withdrawAccount, withdrawAmount);

                    break;

                case 5:

                    System.out.print("Enter Account Number : ");
                    int balanceAccount = sc.nextInt();

                    bank.balanceEnquiry(balanceAccount);

                    break;

                case 6:

                    bank.displayAllAccounts();

                    break;

                case 7:

                    System.out.println("Thank you for using Banking System.");
                    break;

                default:

                    System.out.println("Invalid choice.");
                }

            }
            catch (Exception e) {

                System.out.println("Invalid input. Please enter the correct value.");

                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}