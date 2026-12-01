# NOVA BANK — Bank Account Management System

A simple Java console program that demonstrates a bank account management system using basic object-oriented programming concepts.

## Features

- Creates two separate bank accounts
- Deposits money into an account
- Withdraws money when the amount is valid and the balance is sufficient
- Shows an appropriate message for invalid amounts or insufficient balance
- Displays each account's number, holder, and current balance
- Keeps each account's balance independent

## OOP Concepts

- **Classes and objects:** `BankAccount` defines the account structure, and `a1` and `a2` are separate account objects.
- **Encapsulation:** Account data is stored in private fields.
- **Parameterized constructor:** Initializes each account with its number, holder name, and starting balance.
- **Methods:** `deposit`, `withdraw`, `checkBalance`, and `displayDetails` perform account operations.
- **Independent object state:** Each account object maintains its own balance.

## Compile and Run

Open a terminal in this folder and compile the program:

```bash
javac Main.java
```

Run it with:

```bash
java Main
```
