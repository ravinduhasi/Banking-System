/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// File: src/bankingsystem/BankSystem.java
// Uses: Singleton Pattern (only ONE BankSystem instance)
package bankingsystem;

import java.util.HashMap;
import java.util.Map;

public class BankSystem {
    private static BankSystem instance; // single instance

    private final Map<String, Account> accounts = new HashMap<>();

    private BankSystem() {} // private constructor

    public static BankSystem getInstance() {
        if (instance == null) {
            instance = new BankSystem();
        }
        return instance;
    }

    public void addAccount(Account account) {
        if (accounts.containsKey(account.getAccountNo())) {
            throw new IllegalArgumentException("Account already exists: " + account.getAccountNo());
        }
        accounts.put(account.getAccountNo(), account);
    }

    public Account getAccount(String accountNo) {
        Account a = accounts.get(accountNo);
        if (a == null) throw new IllegalArgumentException("Account not found: " + accountNo);
        return a;
    }

    public boolean hasAccount(String accountNo) {
        return accounts.containsKey(accountNo);
    }
}

