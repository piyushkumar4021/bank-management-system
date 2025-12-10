# Bank Management System (Java)

A simple **console-based Bank Management System** written in Java.  
It allows you to manage users and their bank accounts and perform basic banking operations from the terminal.

This project is mainly focused on practicing **Object-Oriented Programming (OOP)** concepts like abstraction, encapsulation, inheritance, and composition.

---

## ✨ Features

- Create and manage **bank accounts**
- Store and manage **user/customer information**
- Perform basic banking operations such as:
  - Deposit money  
  - Withdraw money  
  - Check account balance  
- Console-based **menu-driven interface**
- Separation of concerns using:
  - Bank logic (`Bank`, `AxisBank`, `BMS`)
  - Console utilities (`ConsoleReader`, `ConsolePrinter`)

---

## 🧱 Project Structure

All files are in the root of the repository:

- `Main.java`  
  Entry point of the application. Starts the program and initializes the bank management system.

- `BMS.java`  
  Acts as the **Bank Management System controller**. Coordinates user input, calls bank operations, and manages the main flow/menus.

- `Bank.java`  
  Represents the main **Bank abstraction**. Contains core operations related to managing accounts and interactions with users.

- `AxisBank.java`  
  A concrete implementation of the `Bank` class. Can be used to represent a specific bank (Axis Bank) with its own behavior or configuration.

- `Account.java`  
  Base class/model for a bank account. Typically contains fields like account number, balance, and references to account holder info.

- `SavingsAccount.java`  
  Extends `Account` to represent a **savings account**, potentially with extra behavior related to savings (like interest rules).

- `User.java`  
  Model class representing a **bank customer** (user).

- `ConsoleReader.java`  
  Utility/helper class for reading input from the console (e.g., using `Scanner`).

- `ConsolePrinter.java`  
  Utility/helper class for printing output/messages to the console in a formatted way.

---

## 🔧 Requirements

- **Java JDK** 8 or higher (11+ recommended)
- Any Java-compatible IDE (IntelliJ IDEA, VS Code, Eclipse, etc.) or just terminal

---

## 🚀 How to Run

### 1. Clone the repository

```bash
git clone https://github.com/piyushkumar4021/bank-management-system.git
cd bank-management-system
