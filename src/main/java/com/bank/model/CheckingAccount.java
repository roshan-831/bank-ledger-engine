package com.bank.model;

import com.bank.exception.*;

public class CheckingAccount extends Account {
  private double overDraftLimit;

  public CheckingAccount(String accountHolder, String accountNumber, double intialBalance, double overDraftLimit) {
    super(accountHolder, accountNumber, intialBalance);
    this.overDraftLimit = overDraftLimit;

  }

  @Override
  public void withdraw(double amount) throws InsufficientBalanceException {
    if (getBalance() - amount < -overDraftLimit) {
      throw new InsufficientBalanceException("You have exceeded the OverDraft Limit ");

    }
    setBalance(getBalance() - amount);
    recordTransaction(new Transaction(TransactionType.WITHDRAW, amount, "Withdraw succesfull"));
  }

  public double getOverDraftLimit() {
    return overDraftLimit;
  }

}
