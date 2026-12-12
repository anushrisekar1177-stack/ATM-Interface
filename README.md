# Task 3 – ATM Interface

A simple Java console-based ATM simulation. It uses two classes: `ATM` for the menu and user interaction, and `BankAccount` for account balance operations.

## Features
- Check account balance.
- Deposit money.
- Withdraw money.
- Prevents deposits or withdrawals that are zero or negative.
- Prevents withdrawals greater than the available balance.
- Displays transaction status and updated balance.

## Demo account
- Opening balance: Rs. 5,000.00

This is a learning simulation only. It does not connect to a real bank, card, PIN, or payment network.

## Requirements
- JDK 8 or later
- Eclipse IDE (or another Java IDE)

## Run in Eclipse
1. Create a Java project named `ATMInterface`.
2. Add both `ATM.java` and `BankAccount.java` to the `src` folder.
3. Run `ATM.java` using **Run As → Java Application**.

## Run from terminal
```bash
javac ATM.java BankAccount.java
java ATM
```

## Concepts used
Classes and objects, encapsulation, methods, `Scanner`, `switch`, loops, conditional statements, and input validation.
