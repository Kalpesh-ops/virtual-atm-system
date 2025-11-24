package com.virtualatm.main;

import com.virtualatm.service.ATMService;
import java.util.Scanner;

/**
 * Main entry point for the Virtual ATM System.
 * Handles user interaction and CLI loop.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ATMService atmService = new ATMService();

        System.out.println("Welcome to Virtual ATM");

        while (true) {
            System.out.print("Enter Account Number: ");
            String accNum = scanner.nextLine();
            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine();

            if (atmService.login(accNum, pin)) {
                System.out.println("Login Successful!");
                boolean loggedIn = true;
                while (loggedIn) {
                    System.out.println("\n--- Main Menu ---");
                    System.out.println("1. Check Balance");
                    System.out.println("2. Withdraw");
                    System.out.println("3. Deposit");
                    System.out.println("4. Mini Statement");
                    System.out.println("5. Change PIN");
                    System.out.println("6. Exit");
                    System.out.print("Choose an option: ");

                    String choice = scanner.nextLine();

                    switch (choice) {
                        case "1":
                            System.out.println("Current Balance: " + atmService.getCurrentAccount().getBalance());
                            break;
                        case "2":
                            System.out.print("Enter amount to withdraw: ");
                            try {
                                double wAmount = Double.parseDouble(scanner.nextLine());
                                atmService.withdraw(wAmount);
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid amount.");
                            }
                            break;
                        case "3":
                            System.out.print("Enter amount to deposit: ");
                            try {
                                double dAmount = Double.parseDouble(scanner.nextLine());
                                atmService.deposit(dAmount);
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid amount.");
                            }
                            break;
                        case "4":
                            atmService.showMiniStatement();
                            break;
                        case "5":
                            System.out.print("Enter old PIN: ");
                            String oldPin = scanner.nextLine();
                            System.out.print("Enter new PIN: ");
                            String newPin = scanner.nextLine();
                            atmService.changePin(oldPin, newPin);
                            break;
                        case "6":
                            loggedIn = false;
                            System.out.println("Logged out.");
                            break;
                        default:
                            System.out.println("Invalid option.");
                    }
                }
            } else {
                System.out.println("Invalid Credentials. Try again.");
            }

            System.out.print("Do you want to exit application? (yes/no): ");
            if (scanner.nextLine().equalsIgnoreCase("yes")) {
                System.out.println("Goodbye!");
                break;
            }
        }
        scanner.close();
    }
}
