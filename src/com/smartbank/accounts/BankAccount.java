package com.smartbank.accounts;

public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private String gender;
    private double balance;
    private double transactionLimit;
    private int pin;
    protected double annualInterestRate;
    String branchCode = "SB-DHK-01";
    private TransactionRecord transactionRecord = new TransactionRecord();

    public BankAccount(String accountNumber, String accountHolderName, String gender,
                       double startingDeposit, int pin, double annualInterestRate) throws Exception {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new Exception("Account number cannot be blank.");
        }
        if (accountHolderName == null || accountHolderName.isBlank()) {
            throw new Exception("Account holder name cannot be blank.");
        }
        if (pin < 1000 || pin > 9999) {
            throw new Exception("PIN must be a four-digit number.");
        }

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.gender = gender;
        this.pin = pin;
        this.annualInterestRate = annualInterestRate;

        if (startingDeposit >= 100.0) {
            balance = startingDeposit;
            transactionRecord.addRecord("Opening deposit of " + startingDeposit + "$ in account " + accountNumber);
        } else {
            balance = 0.0;
            System.out.println("Warning: minimum opening deposit is 100.0$. Account " + accountNumber
                    + " was opened with a balance of 0.0$.");
        }

        if (gender != null && gender.trim().equalsIgnoreCase("Female")) {
            transactionLimit = 5000.0;
        } else {
            transactionLimit = 4500.0;
        }
    }

    private boolean isPinCorrect(int enteredPin) {
        if (enteredPin == pin) {
            return true;
        }
        System.out.println("Access denied: wrong PIN for account " + accountNumber + ".");
        return false;
    }

    public void deposit(double amount, int enteredPin) {
        if (!isPinCorrect(enteredPin)) {
            return;
        }
        if (amount <= 0) {
            System.out.println("Deposit declined: amount must be greater than 0.");
            return;
        }
        if (amount > 20000.0) {
            System.out.println("Deposit declined: a single deposit cannot be more than 20000.0$.");
            return;
        }

        balance = balance + amount;
        transactionRecord.addRecord("Deposit of " + amount + "$ in account " + accountNumber);
        System.out.println("Deposit successful: " + amount + "$ added to account " + accountNumber + ".");
    }

    public void withdraw(double amount, int enteredPin) {
        if (!isPinCorrect(enteredPin)) {
            return;
        }
        if (amount <= 0) {
            System.out.println("Withdrawal declined: amount must be greater than 0.");
            return;
        }
        if (amount > transactionLimit) {
            System.out.println("Withdrawal declined: single transaction limit is " + transactionLimit + "$.");
            return;
        }
        if (amount > balance) {
            System.out.println("Withdrawal declined: insufficient funds. Balance is " + balance + "$.");
            return;
        }

        balance = balance - amount;
        transactionRecord.addRecord("Withdrawal of " + amount + "$ from account " + accountNumber);
        System.out.println("Withdrawal successful: " + amount + "$ taken from account " + accountNumber + ".");
    }

    public void transfer(BankAccount receiverAccount, double amount, int enteredPin) {
        if (!isPinCorrect(enteredPin)) {
            return;
        }
        if (receiverAccount == null) {
            System.out.println("Transfer declined: receiver account does not exist.");
            return;
        }
        if (receiverAccount == this) {
            System.out.println("Transfer declined: you cannot transfer to the same account.");
            return;
        }
        if (amount <= 0) {
            System.out.println("Transfer declined: amount must be greater than 0.");
            return;
        }
        if (amount > transactionLimit) {
            System.out.println("Transfer declined: single transaction limit is " + transactionLimit + "$.");
            return;
        }
        if (amount > balance) {
            System.out.println("Transfer declined: insufficient funds. Balance is " + balance + "$.");
            return;
        }

        balance = balance - amount;
        receiverAccount.balance = receiverAccount.balance + amount;
        transactionRecord.addRecord("Outgoing transfer of " + amount + "$ to account " + receiverAccount.accountNumber);
        receiverAccount.transactionRecord.addRecord("Incoming transfer of " + amount + "$ from account " + accountNumber);
        System.out.println("Transfer successful: " + amount + "$ sent from account " + accountNumber
                + " to account " + receiverAccount.accountNumber + ".");
    }

    public double getBalance(int enteredPin) {
        if (!isPinCorrect(enteredPin)) {
            return -1;
        }
        return balance;
    }

    public String getAccountSummary(int enteredPin) {
        if (!isPinCorrect(enteredPin)) {
            return "Summary not available.";
        }
        String line = "-------------------------------------------";
        return line + "\n"
                + "Account Number : " + accountNumber + "\n"
                + "Holder Name    : " + accountHolderName + "\n"
                + "Gender         : " + gender + "\n"
                + "Current Balance: " + balance + "$\n"
                + "Limit          : " + transactionLimit + "$\n"
                + line;
    }

    public void changePin(int oldPin, int newPin) {
        if (!isPinCorrect(oldPin)) {
            return;
        }
        if (newPin < 1000 || newPin > 9999) {
            System.out.println("PIN change declined: new PIN must be a four-digit number.");
            return;
        }
        pin = newPin;
        System.out.println("PIN changed successfully for account " + accountNumber + ".");
    }

    public void printMiniStatement(int enteredPin) {
        if (!isPinCorrect(enteredPin)) {
            return;
        }
        System.out.println("Mini statement for account " + accountNumber);
        transactionRecord.printRecords();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    String getAuditTag() {
        return "AUDIT-" + branchCode + "-" + accountNumber;
    }

    protected String getHolderName() {
        return accountHolderName;
    }

    protected double getCurrentBalance() {
        return balance;
    }

    protected double calculateAnnualInterest() {
        return balance * annualInterestRate / 100;
    }
}
