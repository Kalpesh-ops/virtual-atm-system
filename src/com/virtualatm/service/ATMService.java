package com.virtualatm.service;

import com.virtualatm.data.DataHandler;
import com.virtualatm.model.Account;
import com.virtualatm.model.Transaction;
import com.virtualatm.util.SecurityUtils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * Service layer handling business logic for ATM operations.
 * 
 * @author Kalpesh Parashar
 */
public class ATMService {
    private Account currentAccount;
    private DataHandler dataHandler;
    private List<Account> accounts;

    public ATMService() {
        this.dataHandler = new DataHandler();
    }

    public boolean login(String accNum, String pin) {
        try {
            accounts = dataHandler.loadAccounts();
            for (Account acc : accounts) {
                if (acc.getAccountNumber().equals(accNum)) {
                    if (SecurityUtils.validatePIN(pin, acc.getEncryptedPin())) {
                        currentAccount = acc;
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error during login: " + e.getMessage());
        }
        return false;
    }

    public void withdraw(double amount) {
        if (currentAccount == null)
            return;
        if (currentAccount.getBalance() >= amount) {
            currentAccount.setBalance(currentAccount.getBalance() - amount);
            updateAccount();
            logTransaction("WITHDRAW", amount);
            System.out.println("Withdrawal successful. New Balance: " + currentAccount.getBalance());
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public void deposit(double amount) {
        if (currentAccount == null)
            return;
        currentAccount.setBalance(currentAccount.getBalance() + amount);
        updateAccount();
        logTransaction("DEPOSIT", amount);
        System.out.println("Deposit successful. New Balance: " + currentAccount.getBalance());
    }

    public void changePin(String oldPin, String newPin) {
        if (currentAccount == null)
            return;
        if (SecurityUtils.validatePIN(oldPin, currentAccount.getEncryptedPin())) {
            currentAccount.setEncryptedPin(SecurityUtils.encryptPIN(newPin));
            updateAccount();
            System.out.println("PIN changed successfully.");
        } else {
            System.out.println("Invalid old PIN.");
        }
    }

    public void showMiniStatement() {
        if (currentAccount == null)
            return;
        System.out.println("--- Mini Statement ---");
        System.out.println("TxnID | Type | Amount | Date");
        try (BufferedReader br = new BufferedReader(new FileReader("data/transactions.csv"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2 && parts[1].equals(currentAccount.getAccountNumber())) {
                    System.out.printf("%s | %s | %s | %s%n", parts[0], parts[2], parts[3], parts[4]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading transactions: " + e.getMessage());
        }
    }

    private void updateAccount() {
        // Update the account in the list and save
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountNumber().equals(currentAccount.getAccountNumber())) {
                accounts.set(i, currentAccount);
                break;
            }
        }
        dataHandler.saveAccounts(accounts);
    }

    private void logTransaction(String type, double amount) {
        String txnId = UUID.randomUUID().toString().substring(0, 8);
        String date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        Transaction t = new Transaction(txnId, currentAccount.getAccountNumber(), type, amount, date);
        dataHandler.logTransaction(t);
    }

    public Account getCurrentAccount() {
        return currentAccount;
    }
}
