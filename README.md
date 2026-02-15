# 🏦 Banking System

A comprehensive Java banking application demonstrating **Object-Oriented Design Patterns** with a command-line interface.

## 📋 Table of Contents
- [Features](#-features)
- [Design Patterns](#-design-patterns)
- [Project Structure](#-project-structure)
- [Technologies Used](#-technologies-used)
- [Getting Started](#-getting-started)
- [Usage](#-usage)
- [Demo Data](#-demo-data)
- [Contributing](#-contributing)

## ✨ Features

- 🆕 **Account Creation** - Create new bank accounts with initial balance
- 💰 **Deposit Operations** - Add money to existing accounts
- 🏧 **Withdrawal Operations** - Withdraw money with balance validation
- 🔄 **Money Transfer** - Transfer funds between accounts safely
- 👀 **Account Viewing** - Display account details and current balance
- 📢 **Transaction Notifications** - Real-time notifications for all operations
- ❌ **Error Handling** - Comprehensive validation and error management

## 🏗️ Design Patterns

This project demonstrates the implementation of key **Object-Oriented Design Patterns**:

### 🔧 Singleton Pattern
- **Class**: `BankSystem`
- **Purpose**: Ensures only one instance of the banking system exists
- **Implementation**: Thread-safe lazy initialization

### 🤝 Mediator Pattern
- **Interface**: `BankMediator`
- **Implementation**: `BankMediatorImpl`
- **Colleagues**: `AccountService`, `TransactionService`, `NotificationService`
- **Purpose**: Centralizes complex communications and control logic between related objects

## 📁 Project Structure

```
Banking-System/
├── BankingSystem/
│   ├── build.xml                    # NetBeans build configuration
│   ├── manifest.mf                  # JAR manifest file
│   ├── nbproject/                   # NetBeans project files
│   │   ├── build-impl.xml
│   │   ├── genfiles.properties
│   │   ├── project.properties
│   │   └── project.xml
│   ├── src/
│   │   └── bankingsystem/
│   │       ├── Account.java              # 💳 Account entity class
│   │       ├── AccountService.java       # 🏪 Account management service
│   │       ├── BankMediator.java        # 🤝 Mediator interface
│   │       ├── BankMediatorImpl.java    # 🤝 Mediator implementation
│   │       ├── BankSystem.java          # 🔧 Singleton bank system
│   │       ├── Main.java                # 🚀 CLI application entry point
│   │       ├── NotificationService.java # 📢 Notification service
│   │       └── TransactionService.java  # 💸 Transaction operations
│   └── test/                        # 🧪 Test files directory
└── README.md                        # 📖 This file
```

## 💻 Technologies Used

- ☕ **Java** - Core programming language
- 🏗️ **NetBeans IDE** - Development environment
- 🎯 **Object-Oriented Design** - Programming paradigm
- 📐 **Design Patterns** - Singleton & Mediator patterns
- ⌨️ **CLI Interface** - Command-line user interaction

## 🚀 Getting Started

### Prerequisites
- ☕ Java Development Kit (JDK) 8 or higher
- 🏗️ NetBeans IDE (recommended) or any Java IDE

### Installation & Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/ravinduhasi/Banking-System.git
   cd Banking-System
   ```

2. **Open in NetBeans**
   - Launch NetBeans IDE
   - Go to `File` → `Open Project`
   - Navigate to `Banking-System/BankingSystem`
   - Click "Open Project"

3. **Build the project**
   ```bash
   # Using NetBeans: Right-click project → "Build"
   # Or use Ant directly:
   ant compile
   ```

4. **Run the application**
   ```bash
   # Using NetBeans: Right-click project → "Run"
   # Or use command line:
   java -cp build/classes bankingsystem.Main
   ```

## 🎮 Usage

Upon running the application, you'll see a menu-driven interface:

```
=== BankingSystem (CLI) ===
1) Create Account
2) Deposit
3) Withdraw
4) Transfer
5) View Account
0) Exit
Select: 
```

### 📝 Operation Examples

#### 🆕 Creating an Account
```
Select: 1
Account No: A1003
Owner Name: John Doe
Initial Balance: 1000
Account created.
[NOTIFY] Account created: A1003
```

#### 💰 Making a Deposit
```
Select: 2
Account No: A1003
Amount: 500
Deposit success.
[NOTIFY] Deposit 500 to A1003
```

#### 🏧 Making a Withdrawal
```
Select: 3
Account No: A1003
Amount: 200
Withdraw success.
[NOTIFY] Withdraw 200 from A1003
```

#### 🔄 Transferring Money
```
Select: 4
From Account: A1003
To Account: A1001
Amount: 300
Transfer success.
[NOTIFY] Transfer 300 from A1003 to A1001
```

#### 👀 Viewing Account Details
```
Select: 5
Account No: A1003
Account No: A1003
Owner    : John Doe
Balance  : 1000
```

## 🎭 Demo Data

The application comes with pre-loaded demo accounts for testing:

| Account No | Owner Name | Initial Balance |
|------------|------------|-----------------|
| A1001      | Ravindu    | 5,000          |
| A1002      | Nimal      | 2,000          |

## 🛡️ Error Handling

The system includes comprehensive error handling for:

- ❌ **Negative amounts** - Prevents negative deposits/withdrawals
- 🚫 **Insufficient balance** - Validates withdrawal limits
- 🔍 **Account not found** - Handles invalid account numbers
- 🔁 **Self-transfer** - Prevents transferring to the same account
- ❌ **Duplicate accounts** - Prevents creating accounts with existing numbers

## 🤝 Contributing

Contributions are welcome! Please feel free to:

1. 🍴 Fork the repository
2. 🌟 Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. 💾 Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. 📤 Push to the branch (`git push origin feature/AmazingFeature`)
5. 🔄 Open a Pull Request

## 👨‍💻 Author

**Ravindu Hasith**
- GitHub: [@ravinduhasi](https://github.com/ravinduhasi)

## 📜 License

This project is part of an Object-Oriented Design Patterns course assignment.

---

⭐ **Star this repository if you found it helpful!** ⭐