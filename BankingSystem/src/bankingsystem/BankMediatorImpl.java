/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// File: src/bankingsystem/BankMediatorImpl.java
// Uses: Mediator Pattern (Concrete Mediator)
// Colleagues (AccountService, TransactionService, NotificationService) talk via this mediator
package bankingsystem;

public class BankMediatorImpl implements BankMediator {
    private final BankSystem system;

    private final AccountService accountService;
    private final TransactionService transactionService;
    private final NotificationService notificationService;

    public BankMediatorImpl(BankSystem system) {
        this.system = system;
        this.accountService = new AccountService(system);
        this.transactionService = new TransactionService(system);
        this.notificationService = new NotificationService();
    }

    @Override
    public void createAccount(String accountNo, String ownerName, int initialBalance) {
        accountService.create(accountNo, ownerName, initialBalance);
        notificationService.notifyMsg("Account created: " + accountNo);
    }

    @Override
    public void deposit(String accountNo, int amount) {
        transactionService.deposit(accountNo, amount);
        notificationService.notifyMsg("Deposit " + amount + " to " + accountNo);
    }

    @Override
    public void withdraw(String accountNo, int amount) {
        transactionService.withdraw(accountNo, amount);
        notificationService.notifyMsg("Withdraw " + amount + " from " + accountNo);
    }

    @Override
    public void transfer(String fromAcc, String toAcc, int amount) {
        transactionService.transfer(fromAcc, toAcc, amount);
        notificationService.notifyMsg("Transfer " + amount + " from " + fromAcc + " to " + toAcc);
    }

    @Override
    public String viewAccount(String accountNo) {
        Account a = system.getAccount(accountNo);
        return "Account No: " + a.getAccountNo() +
                "\nOwner    : " + a.getOwnerName() +
                "\nBalance  : " + a.getBalance();
    }
}

