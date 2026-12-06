package com.smartbank.application;

import com.smartbank.accounts.AccountService;
import com.smartbank.accounts.BankAccount;
import com.smartbank.savings.SavingsAccount;

public class AccessModifierTest {

    public static void runAccessTest(BankAccount bankAccount, int bankAccountPin,
                                     SavingsAccount savingsAccount, int savingsAccountPin) {
        System.out.println("===== ACCESS MODIFIER TEST =====");

        System.out.println("1) Public method getBalance(): " + bankAccount.getBalance(bankAccountPin) + "$");

        System.out.println("2) Default access (AccountService, same package):");
        AccountService accountService = new AccountService();
        accountService.performInternalCheck(bankAccount);

        System.out.println("3) Protected access (SavingsAccount, different package):");
        savingsAccount.showAnnualInterest(savingsAccountPin);

        System.out.println("================================");
    }
}
