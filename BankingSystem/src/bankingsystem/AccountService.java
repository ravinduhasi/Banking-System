/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// File: src/bankingsystem/AccountService.java
// Mediator Pattern: Colleague (does NOT call TransactionService/NotificationService directly)
package bankingsystem;

public class AccountService {
    private final BankSystem system;

    public AccountService(BankSystem system) {
        this.system = system;
    }

    public void create(String accountNo, String ownerName, int initialBalance) {
        system.addAccount(new Account(accountNo, ownerName, initialBalance));
    }
}

