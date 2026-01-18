package com.bank.main;

import com.bank.exception.InsufficientBalanceException;
import com.bank.model.Account;
import com.bank.service.BankService;
import com.bank.util.InputUtil;

public class BankApp {

    public static void main(String[] args) {

        BankService service = new BankService();
        boolean running = true;

        while (running) {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Accounts");
            System.out.println("5. Exit");

            int choice = InputUtil.readInt("Choose option: ");

            try {
                switch (choice) {
                    case 1:
                        int accNo = InputUtil.readInt("Account Number: ");
                        String name = InputUtil.readString("Holder Name: ");
                        double bal = InputUtil.readDouble("Initial Balance: ");
                        service.createAccount(new Account(accNo, name, bal));
                        break;

                    case 2:
                        service.deposit(
                                InputUtil.readInt("Account No: "),
                                InputUtil.readDouble("Amount: "));
                        break;

                    case 3:
                        service.withdraw(
                                InputUtil.readInt("Account No: "),
                                InputUtil.readDouble("Amount: "));
                        break;

                    case 4:
                        service.viewAllAccounts();
                        break;

                    case 5:
                        running = false;
                        System.out.println("👋 Thank you for using Bank App");
                        break;

                    default:
                        System.out.println("❌ Invalid choice");
                }
            } catch (InsufficientBalanceException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
