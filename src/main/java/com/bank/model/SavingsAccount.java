package com.bank.model;

import com.bank.exception.*;

public class SavingsAccount extends Account {

  private double interestRate;
  private double minimumBalance;

  public SavingsAccount(String accountHolder, String accountNumber, double intialBalance, double interestRate,
      double minimumBalance) {
    super(accountHolder, accountNumber, intialBalance);
    this.interestRate = interestRate;
    this.minimumBalance = minimumBalance;
  }

  @Override
  public void withdraw(double amount) throws InsufficientBalanceException {
    if (getBalance() - amount < minimumBalance) {
      throw new InsufficientBalanceException("Savings account must maintain minimum Balance of: " + minimumBalance);
    }
    setBalance(getBalance() - amount);
    recordTransaction(new Transaction(TransactionType.WITHDRAW, amount, "Savings Withdrawal "));
  }

  public void intrest() {
    double gained = getBalance() * interestRate;
    setBalance(getBalance() + gained);
    recordTransaction(new Transaction(TransactionType.DEPOSIT, gained, "Intrest Applied"));

  }

  public double getInterestRate() {
    return interestRate;
  }

  public double getMinimumBalance() {
    return minimumBalance;
  }
}
