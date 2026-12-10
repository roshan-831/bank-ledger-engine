package com.bank.model;

import java.util.UUID;
import java.time.LocalDateTime;

public class Transaction {
  private String id;
  private LocalDateTime time;
  private TransactionType type;
  private double amount;
  private String description;

  public Transaction(TransactionType type, double amount, String description) {
    this.id = UUID.randomUUID().toString();
    this.time = LocalDateTime.now();
    this.type = type;
    this.amount = amount;
    this.description = description;

  }

  public String getId() {
    return id;
  }

  public LocalDateTime getTime() {
    return time;
  }

  public TransactionType getType() {
    return type;
  }

  public double getAmount() {
    return amount;
  }

  public String getDescription() {
    return description;
  }

  @Override
  public String toString() {
    return "Time: " + this.time + " | Type: " + this.type +
        " | Amount: $" + this.amount + " | Note: " + this.description +
        " | ID: " + this.id;
  }

}
