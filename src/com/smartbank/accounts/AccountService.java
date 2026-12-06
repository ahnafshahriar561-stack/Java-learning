package com.smartbank.accounts;

public class AccountService {

    public void performInternalCheck(BankAccount bankAccount) {
        System.out.println("Branch code (default field): " + bankAccount.branchCode);
        System.out.println("Audit tag (default method): " + bankAccount.getAuditTag());
        System.out.println("AccountService and BankAccount are in the same package, so this works.");
    }
}
