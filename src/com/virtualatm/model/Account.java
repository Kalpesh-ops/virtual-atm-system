package com.virtualatm.model;

/**
 * Represents a user account in the Virtual ATM System.
 */
public class Account {
    private String accountNumber;
    private String userName;
    private String encryptedPin;
    private double balance;

    public Account(String accountNumber, String userName, String encryptedPin, double balance) {
        this.accountNumber = accountNumber;
        this.userName = userName;
        this.encryptedPin = encryptedPin;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEncryptedPin() {
        return encryptedPin;
    }

    public void setEncryptedPin(String encryptedPin) {
        this.encryptedPin = encryptedPin;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
