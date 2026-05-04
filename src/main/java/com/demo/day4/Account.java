package com.demo.day4;

public abstract class Account {

    protected int accountNumber;
    protected double balance;

    
    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

   
    public void deposit(double amount) {
        balance += amount;
    }

   
    public abstract double calculateInterest();
}