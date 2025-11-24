package com.virtualatm.model;

/**
 * Represents a financial transaction in the Virtual ATM System.
 * 
 * @author Kalpesh Parashar
 */
public class Transaction {
    private String transactionId;
    private String accountNumber;
    private String type;
    private double amount;
    private String date;

    public Transaction(String transactionId, String accountNumber, String type, double amount, String date) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }
}
