package com.smartbank.accounts;

import java.util.ArrayList;

public class TransactionRecord {
    private ArrayList<String> transactionLines = new ArrayList<>();

    public void addRecord(String transactionLine) {
        transactionLines.add(transactionLine);
    }

    public void printRecords() {
        for (String transactionLine : transactionLines) {
            System.out.println(transactionLine);
        }
    }
}
