package com.smartbank.application;

import java.util.ArrayList;
import java.util.Scanner;
import com.smartbank.accounts.BankAccount;
import com.smartbank.savings.SavingsAccount;

public class AccountManagement {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<BankAccount> accountList = new ArrayList<>();
    static SavingsAccount savingsAccount;

    public static void main(String[] args) {
        try {
            System.out.println("---- Create account 1 ----");
            BankAccount firstAccount = createAccount(false);
            System.out.println("---- Create account 2 ----");
            BankAccount secondAccount = createAccount(false);
            System.out.println("---- Create savings account ----");
            createAccount(true);

            accountList.add(firstAccount);
            accountList.add(secondAccount);
            accountList.add(savingsAccount);

            System.out.println("Enter PIN for account " + firstAccount.getAccountNumber() + ":");
            int firstPin = Integer.parseInt(scanner.nextLine().trim());
            System.out.println("Enter PIN for account " + secondAccount.getAccountNumber() + ":");
            int secondPin = Integer.parseInt(scanner.nextLine().trim());
            System.out.println("Enter PIN for savings account " + savingsAccount.getAccountNumber() + ":");
            int savingsPin = Integer.parseInt(scanner.nextLine().trim());

            runRequiredSequence(firstAccount, firstPin, secondAccount, secondPin);
            AccessModifierTest.runAccessTest(firstAccount, firstPin, savingsAccount, savingsPin);
        } catch (Exception exception) {
            System.out.println("Could not create the accounts: " + exception.getMessage());
            return;
        }

        int choice = -1;
        while (choice != 0) {
            System.out.println("========== BANGLADESH SMART BANK ==========");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer funds");
            System.out.println("4. Check balance");
            System.out.println("5. View account summary");
            System.out.println("6. Change PIN");
            System.out.println("7. View mini statement");
            System.out.println("8. Show savings interest");
            System.out.println("0. Exit");
            System.out.println("Enter your choice:");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice == 0) {
                    System.out.println("Bye bye...");
                } else if (choice < 0 || choice > 8) {
                    System.out.println("Invalid choice: enter a number from 0 to 8.");
                } else {
                    handleChoice(choice);
                }
            } catch (NumberFormatException exception) {
                System.out.println("Please enter numbers only.");
            }
        }
    }

    static BankAccount createAccount(boolean isSavingsAccount) throws Exception {
        System.out.println("Account number:");
        String accountNumber = scanner.nextLine().trim();
        System.out.println("Account holder name:");
        String accountHolderName = scanner.nextLine().trim();
        System.out.println("Gender:");
        String gender = scanner.nextLine().trim();
        System.out.println("Opening deposit:");
        double startingDeposit = Double.parseDouble(scanner.nextLine().trim());
        System.out.println("Set a four-digit PIN:");
        int pin = Integer.parseInt(scanner.nextLine().trim());
        System.out.println("Annual interest rate (%):");
        double annualInterestRate = Double.parseDouble(scanner.nextLine().trim());

        if (isSavingsAccount) {
            savingsAccount = new SavingsAccount(accountNumber, accountHolderName, gender,
                    startingDeposit, pin, annualInterestRate);
            return savingsAccount;
        }
        return new BankAccount(accountNumber, accountHolderName, gender, startingDeposit, pin, annualInterestRate);
    }

    static BankAccount findAccount(String accountNumber) {
        for (BankAccount bankAccount : accountList) {
            if (bankAccount.getAccountNumber().equals(accountNumber)) {
                return bankAccount;
            }
        }
        return null;
    }

    static void handleChoice(int choice) {
        System.out.println("Enter account number:");
        String accountNumber = scanner.nextLine().trim();
        BankAccount selectedAccount = findAccount(accountNumber);
        if (selectedAccount == null) {
            System.out.println("There is no account with the number " + accountNumber + ".");
            return;
        }

        System.out.println("Enter your PIN:");
        int enteredPin = Integer.parseInt(scanner.nextLine().trim());

        switch (choice) {
            case 1:
                System.out.println("Enter deposit amount:");
                double depositAmount = Double.parseDouble(scanner.nextLine().trim());
                selectedAccount.deposit(depositAmount, enteredPin);
                break;
            case 2:
                System.out.println("Enter withdrawal amount:");
                double withdrawalAmount = Double.parseDouble(scanner.nextLine().trim());
                selectedAccount.withdraw(withdrawalAmount, enteredPin);
                break;
            case 3:
                System.out.println("Enter transfer amount:");
                double transferAmount = Double.parseDouble(scanner.nextLine().trim());
                System.out.println("Enter receiver account number:");
                String receiverAccountNumber = scanner.nextLine().trim();
                BankAccount receiverAccount = findAccount(receiverAccountNumber);
                if (receiverAccount == null) {
                    System.out.println("There is no account with the number " + receiverAccountNumber + ".");
                } else {
                    selectedAccount.transfer(receiverAccount, transferAmount, enteredPin);
                }
                break;
            case 4:
                double currentBalance = selectedAccount.getBalance(enteredPin);
                if (currentBalance >= 0) {
                    System.out.println("Current balance: " + currentBalance + "$");
                }
                break;
            case 5:
                System.out.println(selectedAccount.getAccountSummary(enteredPin));
                break;
            case 6:
                System.out.println("Enter your new PIN:");
                int newPin = Integer.parseInt(scanner.nextLine().trim());
                selectedAccount.changePin(enteredPin, newPin);
                break;
            case 7:
                selectedAccount.printMiniStatement(enteredPin);
                break;
            case 8:
                if (accountNumber.equals(savingsAccount.getAccountNumber())) {
                    savingsAccount.showAnnualInterest(enteredPin);
                } else {
                    System.out.println("Account " + accountNumber + " is not a savings account.");
                }
                break;
        }
    }

    static void runRequiredSequence(BankAccount firstAccount, int firstPin,
                                    BankAccount secondAccount, int secondPin) {
        System.out.println("===== REQUIRED TRANSACTION SEQUENCE =====");
        System.out.println(firstAccount.getAccountSummary(firstPin));
        System.out.println(secondAccount.getAccountSummary(secondPin));

        firstAccount.deposit(3500.0, firstPin);
        firstAccount.withdraw(1500.0, firstPin);
        firstAccount.transfer(secondAccount, 2000.0, firstPin);

        System.out.println("Final balance of account " + firstAccount.getAccountNumber() + ": "
                + firstAccount.getBalance(firstPin) + "$");
        System.out.println("Final balance of account " + secondAccount.getAccountNumber() + ": "
                + secondAccount.getBalance(secondPin) + "$");

        firstAccount.printMiniStatement(firstPin);
        secondAccount.printMiniStatement(secondPin);
        System.out.println("=========================================");
    }
}
