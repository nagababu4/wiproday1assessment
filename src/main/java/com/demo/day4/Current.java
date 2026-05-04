package com.demo.day4;

public class Current extends Account {

    public Current(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double calculateInterest() {
        return 0.0;
    }
}