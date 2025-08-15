package com.bank.services;

import com.bank.exception.InvalidAmountException;
import com.bank.exception.InsufficientFundsException;
import com.bank.model.Account;
import java.util.HashMap;
import java.util.Map;

public class BankService {
    private final Map<String, Account> accounts = new HashMap<>();

    public String createAccount(String accountHolderName) {
        Account account = new Account(accountHolderName, 0.0);
        accounts.put(account.getAccountNumber(), account);
        return account.getAccountNumber();
    }

    public void deposit(String accountNumber, double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be positive");
        }
        
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        
        account.deposit(amount);
    }

    public void withdraw(String accountNumber, double amount) throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be positive");
        }
        
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        
        account.withdraw(amount);
    }

    public double getBalance(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        return account.getBalance();
    }
}
