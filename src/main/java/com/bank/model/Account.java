package com.bank.model;

import java.util.*;
import com.bank.exception.*;

public abstract class Account {
  private String accountHolder;
  private String accountNumber;
  private double balance;
  private List<Transaction> transactions;

  public Account(String accountHolder, String accountNumber, double initialBalance) {
    this.accountHolder = accountHolder;
    this.accountNumber = accountNumber;
    this.balance = initialBalance;
    this.transactions = new ArrayList<>();
  }

  public void deposit(double amount) {
    if (amount < 0) {
      throw new IllegalArgumentException("Deposit must be positive!! ");
    }
    this.balance += amount;
    this.transactions.add(new Transaction(TransactionType.DEPOSIT, amount, "Amount is depositted to the account"));
  }

  public abstract void withdraw(double amount) throws InsufficientBalanceException;

  public void recordTransaction(Transaction transaction) {
    this.transactions.add(transaction);
  }

  public void setBalance(double newBalance) {
    this.balance = newBalance;
  }

  public String getAccountHolder() {
    return accountHolder;
  }

  public String getAccountNumber() {
    return accountNumber;
  }

  public double getBalance() {
    return balance;
  }

  public List<Transaction> getTransactions() {
    return transactions;
  }

}
