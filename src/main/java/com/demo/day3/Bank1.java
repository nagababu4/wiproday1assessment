package com.demo.day3;

public class Bank1 {

    
    public static int accountno;
    public static String accountName;
    public static double balance;
    public String type;
    
    public Bank1(int accountno, String accountName, double balance, String type) {
        Bank1.accountno = accountno;
     
        if (accountName != null && !accountName.isEmpty()) {
            Bank1.accountName = accountName;
        } else {
            Bank1.accountName = "Unknown";
        }

       
        if (balance >= 1000) {
            Bank1.balance = balance;
        } else {
            System.out.println("Minimum balance should be ₹1000. Setting balance to ₹1000.");
            Bank1.balance = 1000;
        }
        
        if (type.equalsIgnoreCase("Savings") || type.equalsIgnoreCase("Current")) {
            this.type = type;
        } else {
            this.type = "Savings"; 
        }
    }
    
    public static int getAccountno() {
        return accountno;
    }
    public String getAccountName() {
        return accountName;
    }
    public double getBalance() {
        return balance;
    }
    public String getType() {
        return type;
    }
   
    public void setAccountName(String accountName) {
        if (accountName != null && !accountName.isEmpty()) {
            this.accountName = accountName;
        } else {
            System.out.println("Invalid name. Update failed.");
        }
    }
    public void setType(String type) {
        if (type.equalsIgnoreCase("Savings") || type.equalsIgnoreCase("Current")) {
            this.type = type;
        } else {
            System.out.println("Invalid account type.");
        }
    }
    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 50000) {
            balance += amount;
            return true;
        }
        return false;
    }
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= 1000) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void displayAccount() {
        System.out.println("Account Details");
        System.out.println("Account Number : " + accountno);
        System.out.println("Holder Name    : " + accountName);
        System.out.println("Account Type   : " + type);
        System.out.println("Balance        : " + balance);
   }

}
