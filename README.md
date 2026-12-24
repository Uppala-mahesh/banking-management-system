# 🏦 Advanced Banking Management System (Java Desktop GUI)

A robust, enterprise-inspired desktop banking application built with **Java Swing** for the GUI, implementing a structured **Object-Oriented Programming (OOP)** model, custom exception handling, and persistent data storage using **Java Object Serialization**.

The application offers two distinct, fully-functional interfaces: a **Customer Portal** for personal banking, investments, loans, and support; and an **Administrator Dashboard** for managing customer data, processing batch deletions, and responding to support queries.

---

## ✨ Features

### 👤 Customer Portal
*   **Secure Authentication**: Login, signup, and secure password recovery backed by security question verification.
*   **Balance Dashboard**: Live summary of savings, active loans, and total investments.
*   **Transactions**: Perform deposits, withdrawals, and instant funds transfers with automated validation.
*   **Investment Center**: Open and track interest-bearing fixed deposits and investments.
*   **Loan Management**: Apply for loans, view dynamic interest schedules, and repay balances.
*   **Support System**: Submit support tickets directly to the administration queue and track resolution status.

### 🔑 Administrator Dashboard
*   **Customer Directory**: View, filter, and search a comprehensive database of registered customer accounts.
*   **Account Controls**: Instantly delete inactive accounts or perform **batch deletions** via comma-separated account lists.
*   **Support Desk**: Read support tickets, draft responses, and mark issues as resolved in real-time.
*   **Audit logs**: Inspect detailed customer profile structures, including security questions, loan schedules, and investment portfolios.

---

## 🛠️ Technology Stack & Architecture

*   **Language**: Java 17+ (OOP paradigm, Interfaces, and Exception Hierarchy)
*   **Graphics / UI**: Java Swing (JFrame, JPanel, JTabbedPane, JTable, LayoutManagers)
*   **Data Persistence**: Java Object Serialization (`java.io.Serializable`) via `.dat` files
*   **Asynchronous Tasks**: Background task execution logic within action handlers

---

## 📁 Project Structure

The project follows a standard Java directory layout, separating source code, compiled binaries, and libraries:

```
banking-management-system/
├── src/
│   └── bankingmanagementsystem/
│       ├── Account.java              # Represents customer bank accounts
│       ├── AccountNumberGenerator.java # Utility to generate unique IDs
│       ├── ActionHandler.java        # Core logic controller for GUI actions
│       ├── Admin.java                # Admin credentials and verification
│       ├── BankingSystem.java        # Backend registry for admins and customers
│       ├── Customer.java             # Main user entity with account profiles
│       ├── DataManager.java          # Handles binary serialization (.dat files)
│       ├── IAccount.java             # Core banking interface (deposit/withdraw)
│       ├── Investment.java           # Fixed deposit and investment records
│       ├── Loan.java                 # Loan request and balance tracker
│       ├── MenuManager.java          # Context helper for user flows
│       ├── Message.java              # Customer support tickets
│       ├── PasswordResetManager.java  # Custom security Q&A password resets
│       ├── Transaction.java          # Transaction logs (amount, type, timestamp)
│       │
│       ├── bankgui/                  # SWING GUI COMPONENTS
│       │   ├── AdminDashboard.java    # Admin console layout and tabs
│       │   ├── BankingSystemGUI.java  # Main application window manager
│       │   ├── CustomerDashboard.java # Customer UI console
│       │   ├── ForgotPasswordPanel.java # Password recovery panel
│       │   ├── LoginPanel.java        # Authenticating screen
│       │   └── RegistrationPanel.java # New customer registration form
│       │
│       └── exceptions/               # CUSTOM EXCEPTION HANDLERS
│           ├── AccountNotFoundException.java
│           ├── InsufficientFundsException.java
│           ├── InvalidAmountException.java
│           ├── InvalidInputException.java
│           └── LoanNotFoundException.java
│
├── lib/                              # External dependencies
├── bin/                              # Generated class binaries (compiled locally)
├── admin.dat                         # Serialized database file for administrators
├── customers.dat                     # Serialized database file for customers
├── support_messages.dat              # Serialized database file for support tickets
└── README.md                         # This documentation
```

---

## 💻 Class Specifications

### Core Engine & Data Model
*   **`Customer`**: Holds customer records. Attributes include name, email, phone, hashed password, security question answer, active balance, loan profile, and lists of investments and transactions.
*   **`Account`**: Extends account details. Implements `IAccount`, handling transactional updates and appending records to the customer's transaction logs.
*   **`DataManager`**: Standardizes reading and writing objects to binary `.dat` files. Uses `FileInputStream`, `FileOutputStream`, `ObjectInputStream`, and `ObjectOutputStream` to load and save data, ensuring that account balances persist across sessions.
*   **`PasswordResetManager`**: Encapsulates security verification and token generation using `java.util.UUID` for safe credential resets.

### GUI Management
*   **`BankingSystemGUI`**: The central controller window that toggles between different display cards (`LoginPanel`, `RegistrationPanel`, `ForgotPasswordPanel`, `CustomerDashboard`, and `AdminDashboard`) depending on the current application state.
*   **`ActionHandler`**: Connects Swing button action listeners with backend operations, implementing background tasks (`CustomerActionTask`, `AccountDeletionTask`) to maintain responsive GUI states.

### Exception Architecture
Custom checked exceptions ensure that invalid user actions are trapped gracefully and presented as popup dialogs rather than crashing the system:
*   `AccountNotFoundException`: Thrown if a target transfer account or admin search target does not exist.
*   `InsufficientFundsException`: Triggered if a customer attempts a withdrawal or transfer exceeding their balance.
*   `InvalidAmountException`: Thrown when negative or zero amounts are inputted for financial activities.

---

## 🚀 How to Run the Application

### Prerequisites
*   Java Development Kit (JDK) 17 or higher installed.
*   An IDE (VS Code with Java Extensions, Eclipse, or IntelliJ IDEA) or command-line compiler.

### Option 1: Running from Terminal (CLI)
1.  Navigate to the repository folder:
    ```bash
    cd banking-management-system
    ```
2.  Compile the source files to a build directory:
    ```bash
    javac -d bin src/bankingmanagementsystem/*.java src/bankingmanagementsystem/bankgui/*.java src/bankingmanagementsystem/exceptions/*.java
    ```
3.  Execute the main application GUI:
    ```bash
    java -cp bin bankingmanagementsystem.bankgui.BankingSystemGUI
    ```

### Option 2: Running in VS Code
1.  Open the workspace folder in VS Code.
2.  Install the **Extension Pack for Java** if prompted.
3.  Open `src/bankingmanagementsystem/bankgui/BankingSystemGUI.java`.
4.  Click the **Run** button at the top right of the file.

---

## 🔒 Security & Data Integrity Notes

1.  **Object Serialization**: All database objects are serialized directly. Do not edit `.dat` files manually using a text editor, as it will corrupt the binary structure and prevent the application from starting.
2.  **Validation**: Both text field bounds and transactional arguments are validated on input. Any parsing anomalies immediately throw an `InvalidInputException`, preventing corrupted states from entering files.
