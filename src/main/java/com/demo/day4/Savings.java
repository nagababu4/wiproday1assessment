package com.demo.day4;

public class Savings extends Account {

    public Savings(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double calculateInterest() {
        return balance * 0.04;
    }
    
}
