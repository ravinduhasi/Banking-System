/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// File: src/bankingsystem/TransactionService.java
// Mediator Pattern: Colleague (all operations coordinated by mediator)
package bankingsystem;

public class TransactionService {
    private final BankSystem system;

    public TransactionService(BankSystem system) {
        this.system = system;
    }

    public void deposit(String accountNo, int amount) {
        system.getAccount(accountNo).deposit(amount);
    }

    public void withdraw(String accountNo, int amount) {
        system.getAccount(accountNo).withdraw(amount);
    }

    public void transfer(String fromAcc, String toAcc, int amount) {
        if (fromAcc.equals(toAcc)) throw new IllegalArgumentException("Cannot transfer to same account");

        // ensure both exist
        Account from = system.getAccount(fromAcc);
        Account to = system.getAccount(toAcc);

        from.withdraw(amount);
        to.deposit(amount);
    }
}
