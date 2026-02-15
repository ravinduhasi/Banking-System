/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
// File: src/bankingsystem/BankMediator.java
// Uses: Mediator Pattern (interface)
package bankingsystem;

public interface BankMediator {
    void createAccount(String accountNo, String ownerName, int initialBalance);
    void deposit(String accountNo, int amount);
    void withdraw(String accountNo, int amount);
    void transfer(String fromAcc, String toAcc, int amount);
    String viewAccount(String accountNo);
}
