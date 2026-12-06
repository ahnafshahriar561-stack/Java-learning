package com.smartbank.savings;

import com.smartbank.accounts.BankAccount;

public class SavingsAccount extends BankAccount {

    public SavingsAccount(String accountNumber, String accountHolderName, String gender,
                          double startingDeposit, int pin, double annualInterestRate) throws Exception {
        super(accountNumber, accountHolderName, gender, startingDeposit, pin, annualInterestRate);
    }

    public void showAnnualInterest() {
        System.out.println("Account Holder : " + getHolderName());
        System.out.println("Current Balance: " + getCurrentBalance() + "$");
        System.out.println("Interest Rate  : " + annualInterestRate + "%");
        System.out.println("Annual Interest: " + calculateAnnualInterest() + "$");
    }

    public void showAnnualInterest(int enteredPin) {
        if (getBalance(enteredPin) >= 0) {
            showAnnualInterest();
        }
    }
}
