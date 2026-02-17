package com.app.basic;
import java.util.*;
import java.util.HashMap;

class BankAccount {
    // accountNumber, accountHolderName, balance
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    
    BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    
    public void Deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            System.out.println("Amount Deposited ");
        } else {
            System.out.println("Failed to deposit");
        }
    }
    
    public void WithDraw(double amount) {
        if(amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn Successfully ");
        } else {
            System.out.println("Failed to withdraw ");
        }
    }
    public double getbalance() {
        return balance;
    }
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    @Override
    public String toString() {
        return "AccountNumber: " + accountNumber + 
               ", Holder: " + accountHolderName + 
               ", Balance: " + balance;
    }
}

class Bank {
    private HashMap<String, BankAccount> accounts = new HashMap<>();
    public void addAccount(BankAccount account) {
        accounts.put(account.getAccountNumber(), account);
    }
    
    public BankAccount getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
    public void displayAllAccounts() {
        if(accounts.isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            for(BankAccount acc : accounts.values()) {
                System.out.println(acc);
            }
        }
    }
}

public class BankManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        Bank bank = new Bank();
        while(true) {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Balance Inquiry");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            switch(choice) {
                case 1:
                    System.out.println("Enter Account Number: ");
                    String accountNumber = sc.next();
                    System.out.println("Enter Account Holder name: ");
                    String accountName = sc.next();
                    System.out.println("Enter initial Balance: ");
                    double balance = sc.nextDouble();
                    BankAccount account = new BankAccount(accountNumber, accountName, balance);
                    bank.addAccount(account);
                    System.out.println("Account Created Successfully");
                    break;
                case 2:
                    System.out.println("Enter the account number: ");
                    String accNum1 = sc.next();
                    BankAccount acc1 = bank.getAccount(accNum1);
                    if(acc1 != null) {
                        System.out.println("Enter Deposited amount: ");
                        double deposit = sc.nextDouble();
                        acc1.Deposit(deposit);
                    } else {
                        System.out.println("Invalid Credentials");
                    }
                    break;
                case 3:
                    System.out.println("Enter the account number: ");
                    String accNum2 = sc.next();
                    BankAccount acc2 = bank.getAccount(accNum2);
                    if(acc2 != null) {
                        System.out.println("Enter the amount: ");
                        double withdraw = sc.nextDouble();
                        acc2.WithDraw(withdraw);
                    } else {
                        System.out.println("Invalid Credentials");
                    }
                    break;
                case 4:
                    System.out.println("Enter the account number: ");
                    String accNum3 = sc.next();
                    BankAccount acc3 = bank.getAccount(accNum3);
                    if(acc3 != null) {
                    	System.out.println("Account Holder: " + acc3.getAccountHolderName());
                        System.out.println("Balance: " + acc3.getbalance());
                    } else {
                        System.out.println("Invalid Credentials");
                    }
                    break;
                case 5:
                    bank.displayAllAccounts();
                    break;
                case 6:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Try again.");          
            }
        }   
    }
}