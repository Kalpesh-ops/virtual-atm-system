# Virtual ATM System
### Created by: Kalpesh Parashar

## 📦 Quick Run (Executable)
To run the application immediately without compiling:

```bash
java -jar VirtualATM.jar
```

*Note: Ensure the `data` folder is in the same directory as the jar file.*

## Overview
A brief paragraph describing the project as a Java-based Console Application that simulates core banking operations using a file-based database. It provides a realistic simulation of ATM functionalities including authentication, transaction processing, and record keeping.

## Features
- User Login with PIN Validation (Encrypted).
- Cash Deposit & Withdrawal with validation.
- Mini-statement (History of last transactions).
- Persistent Storage (Data remains after closing app).

## Technologies/Tools Used
- **Language:** Java (JDK 8+)
- **Architecture:** MVC (Model-View-Controller)
- **Storage:** CSV (File I/O)
- **Version Control:** Git

## Steps to Install & Run
- Run the standalone file: `java -jar VirtualATM.jar`
- Windows users can double-click `run.bat`. Mac/Linux users run `./run.sh`.
- Or compile manually: `javac -d bin src/com/virtualatm/**/*.java` then `java -cp bin com.virtualatm.main.Main`

## Instructions for Testing
- **Default User ID:** 1001
- **PIN:** 1234
- Check `data/transactions.csv` to see the transaction history updates.
