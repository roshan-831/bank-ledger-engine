
package com.bank.model;

import com.bank.exception.*;
import com.bank.service.*;
import com.bank.*;

import java.util.*;

public class Main {
  public static void main(String[] args) {
    BankEngine engine = new BankEngine();
    Scanner sc = new Scanner(System.in);
    boolean running = true;

    System.out.println("Welcome to the bank management system.");

    while (running) {
      System.out.println("\n---- Main Menu ----");
      System.out.println("1. Create a new Account");
      System.out.println("2. View Account Details");
      System.out.println("3. Transfer Money");
      System.out.println("4. Exit");
      System.out.print("Choose an option: ");

      int choice = 0;
      String choiceInput = sc.nextLine().replaceAll("[^0-9]", "");
      if (choiceInput.isEmpty()) {
        System.out.println("Invalid choice. Please enter a proper choice. ");
        continue;
      }
      choice = Integer.parseInt(choiceInput);
      if (choice == 1) {
        System.out.println("\n__________Create  New Account__________");

        int type = 0;
        while (true) {
          System.out.print("Enter Account type(1. Checkings Account, 2. Saving Account ): ");
          String typeInput = sc.nextLine().replaceAll("[^0-9]", "");
          if (!typeInput.isEmpty()) {
            type = Integer.parseInt(typeInput);
            if (type == 1 || type == 2)
              break;
          }
          System.out.println("Type cannot be left blank. Please select a valid option. ");
        }
        String holder = "";
        while (true) {
          System.out.print("Enter the Account Holder Name: ");
          holder = sc.nextLine().trim();
          if (!holder.isEmpty()) {
            break;
          }
          System.out.println("Holder name cannot be empty. Please tyr again. ");

        }
        String id = "";
        while (true) {
          System.out.print("Enter the Account Number: ");
          id = sc.nextLine().trim();
          if (!id.isEmpty()) {
            break;
          }
          System.out.println("Account number cannot be empty. ");
        }

      }
    }
    sc.close();
  }
}
