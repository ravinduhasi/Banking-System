/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// File: src/bankingsystem/Account.java
package bankingsystem;

public class Account {
    private final String accountNo;
    private final String ownerName;
    private int balance;

    public Account(String accountNo, String ownerName, int initialBalance) {
        if (initialBalance < 0) throw new IllegalArgumentException("Initial balance cannot be negative");
        this.accountNo = accountNo;
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    public String getAccountNo() { return accountNo; }
    public String getOwnerName() { return ownerName; }
    public int getBalance() { return balance; }

    public void deposit(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be > 0");
        balance += amount;
    }

    public void withdraw(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be > 0");
        if (amount > balance) throw new IllegalArgumentException("Insufficient balance");
        balance -= amount;
    }
}

