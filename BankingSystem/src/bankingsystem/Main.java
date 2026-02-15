/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankingsystem;

import java.util.Scanner;

/**
 *
 * @author Ravindu Hasith
 */
public class Main {
    public static void main(String[] args) {
        BankMediator mediator = new BankMediatorImpl(BankSystem.getInstance()); // Mediator + Singleton
        Scanner sc = new Scanner(System.in);

        // demo data
        mediator.createAccount("A1001", "Ravindu", 5000);
        mediator.createAccount("A1002", "Nimal", 2000);

        while (true) {
            System.out.println("\n=== BankingSystem (CLI) ===");
            System.out.println("1) Create Account");
            System.out.println("2) Deposit");
            System.out.println("3) Withdraw");
            System.out.println("4) Transfer");
            System.out.println("5) View Account");
            System.out.println("0) Exit");
            System.out.print("Select: ");

            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Account No: ");
                        String acc = sc.nextLine().trim();
                        System.out.print("Owner Name: ");
                        String name = sc.nextLine().trim();
                        System.out.print("Initial Balance: ");
                        int bal = Integer.parseInt(sc.nextLine().trim());
                        mediator.createAccount(acc, name, bal);
                        System.out.println("Account created.");
                    }
                    case "2" -> {
                        System.out.print("Account No: ");
                        String acc = sc.nextLine().trim();
                        System.out.print("Amount: ");
                        int amt = Integer.parseInt(sc.nextLine().trim());
                        mediator.deposit(acc, amt);
                        System.out.println("Deposit success.");
                    }
                    case "3" -> {
                        System.out.print("Account No: ");
                        String acc = sc.nextLine().trim();
                        System.out.print("Amount: ");
                        int amt = Integer.parseInt(sc.nextLine().trim());
                        mediator.withdraw(acc, amt);
                        System.out.println("Withdraw success.");
                    }
                    case "4" -> {
                        System.out.print("From Account: ");
                        String from = sc.nextLine().trim();
                        System.out.print("To Account: ");
                        String to = sc.nextLine().trim();
                        System.out.print("Amount: ");
                        int amt = Integer.parseInt(sc.nextLine().trim());
                        mediator.transfer(from, to, amt);
                        System.out.println("Transfer success.");
                    }
                    case "5" -> {
                        System.out.print("Account No: ");
                        String acc = sc.nextLine().trim();
                        System.out.println(mediator.viewAccount(acc));
                    }
                    case "0" -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }
}
