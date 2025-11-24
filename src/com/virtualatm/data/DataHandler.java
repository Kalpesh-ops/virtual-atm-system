package com.virtualatm.data;

import com.virtualatm.model.Account;
import com.virtualatm.model.Transaction;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles CSV file operations for data persistence.
 * 
 * @author Kalpesh Parashar
 */
public class DataHandler {
    private static final String USERS_FILE = "data/users.csv";
    private static final String TRANSACTIONS_FILE = "data/transactions.csv";

    public List<Account> loadAccounts() throws FileNotFoundException {
        List<Account> accounts = new ArrayList<>();
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            throw new FileNotFoundException("Users file not found: " + USERS_FILE);
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;
            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String accNum = parts[0].trim();
                    String userName = parts[1].trim();
                    String encPin = parts[2].trim();
                    double balance = Double.parseDouble(parts[3].trim());
                    accounts.add(new Account(accNum, userName, encPin, balance));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading accounts: " + e.getMessage());
        }
        return accounts;
    }

    public void saveAccounts(List<Account> accounts) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(USERS_FILE))) {
            pw.println("AccountNumber,UserName,EncryptedPin,Balance");
            for (Account acc : accounts) {
                pw.printf("%s,%s,%s,%.2f%n", acc.getAccountNumber(), acc.getUserName(), acc.getEncryptedPin(),
                        acc.getBalance());
            }
        } catch (IOException e) {
            System.err.println("Error saving accounts: " + e.getMessage());
        }
    }

    public void logTransaction(Transaction t) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(TRANSACTIONS_FILE, true))) {
            pw.printf("%s,%s,%s,%.2f,%s%n", t.getTransactionId(), t.getAccountNumber(), t.getType(), t.getAmount(),
                    t.getDate());
        } catch (IOException e) {
            System.err.println("Error logging transaction: " + e.getMessage());
        }
    }
}
