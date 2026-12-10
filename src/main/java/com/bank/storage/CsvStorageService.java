package com.bank.storage;

import com.bank.model.Account;
import com.bank.model.CheckingAccount;
import com.bank.model.SavingsAccount;

import java.io.*;
import java.util.*;

public class CsvStorageService {
  private final String filePath = "account.csv";

  public void saveAccounts(Map<String, Account> accounts) {

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
      for (Account acc : accounts.values()) {
        String type = "";
        double specialValue = 0.0;
        double minBalance = 0.0;

        if (acc instanceof CheckingAccount checking) {
          type = "Checking";
          specialValue = checking.getOverDraftLimit();
        } else if (acc instanceof SavingsAccount savings) {
          type = "Savings";
          specialValue = savings.getInterestRate();
          minBalance = savings.getMinimumBalance();
        }
        writer.write(String.format("%s,%s,%s,%.2f,%.2f,%.2f",
            type, acc.getAccountNumber(), acc.getAccountHolder(),
            acc.getBalance(), specialValue, minBalance));
        writer.newLine();
      }
      System.out.println("Accounts successfully saved to " + filePath);
    } catch (IOException e) {
      System.out.println("Error saving accounts: " + e.getMessage());
    }
  }

  public Map<String, Account> loadAccounts() {
    Map<String, Account> loadedAccounts = new HashMap<>();
    File file = new File(filePath);

    if (!file.exists()) {
      return loadedAccounts;
    }

    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
      String line;
      while ((line = reader.readLine()) != null) {
        String[] parts = line.split(",");

        if (parts.length == 6) {
          String type = parts[0];
          String id = parts[1];
          String holder = parts[2];
          double balance = Double.parseDouble(parts[3]);
          double specialValue = Double.parseDouble(parts[4]);
          double minBalance = Double.parseDouble(parts[5]);

          Account account = null;
          if ("Checking".equals(type)) {
            account = new CheckingAccount(holder, id, balance, specialValue);
          } else if ("Savings".equals(type)) {
            account = new SavingsAccount(holder, id, balance, specialValue, minBalance);
          }

          if (account != null) {
            loadedAccounts.put(id, account);
          }
        }
      }
    } catch (IOException | NumberFormatException e) {
      System.out.println("Error loading accounts: " + e.getMessage());
    }
    return loadedAccounts;
  }
}
