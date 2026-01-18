package com.bank.service;

import com.bank.exception.InsufficientBalanceException;
import com.bank.model.Account;

import java.util.ArrayList;
import java.util.List;

public class BankService {

    private List<Account> accounts = new ArrayList<>();

    public void createAccount(Account account) {
        accounts.add(account);
        System.out.println("✅ Account created successfully");
    }

    public Account getAccount(int accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }
        return null;
    }

    public void deposit(int accNo, double amount) {
        Account acc = getAccount(accNo);
        if (acc != null) {
            acc.deposit(amount);
            System.out.println("✅ Amount deposited");
        } else {
            System.out.println("❌ Account not found");
        }
    }

    public void withdraw(int accNo, double amount) throws InsufficientBalanceException {
        Account acc = getAccount(accNo);
        if (acc == null) {
            System.out.println("❌ Account not found");
            return;
        }
        if (acc.getBalance() < amount) {
            throw new InsufficientBalanceException("❌ Insufficient balance");
        }
        acc.withdraw(amount);
        System.out.println("✅ Withdrawal successful");
    }

    public void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("⚠️ No accounts available");
            return;
        }
        for (Account acc : accounts) {
            System.out.println(acc);
        }
    }
}
