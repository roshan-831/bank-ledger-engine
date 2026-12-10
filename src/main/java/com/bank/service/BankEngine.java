package com.bank.service;

import com.bank.model.Account;
import java.util.*;
import com.bank.exception.*;
import com.bank.storage.CsvStorageService;

public class BankEngine {
  private Map<String, Account> accounts;
  private CsvStorageService storage;

  public BankEngine() {
    this.storage = new CsvStorageService();
    this.accounts = storage.loadAccounts();

  }

  public void addAccount(Account account) {
    this.accounts.put(account.getAccountNumber(), account);
    this.storage.saveAccounts(this.accounts);
  }

  public Account getAccount(String accountNumber) throws AccountNotFoundException {
    if (!accounts.containsKey(accountNumber)) {
      throw new AccountNotFoundException("Account " + accountNumber + " does not exist. ");
    }
    return accounts.get(accountNumber);
  }

  public void transfer(String fromAccountNumber, String toAccountNumber, double amount)
      throws AccountNotFoundException, InsufficientBalanceException {
    Account sender = getAccount(fromAccountNumber);
    Account reciver = getAccount(toAccountNumber);
    sender.withdraw(amount);
    reciver.deposit(amount);
    this.storage.saveAccounts(this.accounts);

  }
}
