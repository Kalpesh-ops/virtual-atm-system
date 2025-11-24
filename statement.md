# Project Statement
**Student Name:** Kalpesh Parashar
**Project:** Virtual ATM System

## 1. Problem Statement
Traditional banking simulations often lack persistence or security, resetting data every time the application restarts. This project solves that limitation by creating a lightweight, secure ATM simulation that persists data across sessions using file-based storage, without the overhead of heavy database dependencies.

## 2. Scope of the Project

### In Scope
- User authentication with secure login.
- Encrypted PIN storage using Base64 encoding.
- Balance inquiry.
- Cash withdrawal and deposit functionality.
- PIN change capability.
- Mini-statement generation.
- Real-time transaction logging.

### Out of Scope
- Physical card integration.
- Inter-bank transfers.
- Real currency dispensing hardware integration.

## 3. Target Users
Bank customers who need to perform self-service banking transactions securely via a terminal interface.

## 4. High-level Features
- **Secure Authentication:** Utilizes Base64 PIN encryption to ensure user credentials are not stored in plain text.
- **Data Persistence:** Implements custom CSV file handling for users and transaction logs, ensuring data integrity across sessions.
- **Transaction Tracking:** Provides real-time logging of all financial activities for audit and user review.
