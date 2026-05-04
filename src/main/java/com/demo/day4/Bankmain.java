package com.demo.day4;

public class Bankmain {
    public static void main(String[] args) {

        Account savings = new Savings(101, 10000);
        savings.deposit(0);
        System.out.println("Savings Account Interest: " + savings.calculateInterest());

        Account current = new Current(102, 10000);
        current.deposit(0);
        System.out.println("Current Account Interest: " + current.calculateInterest());
    }
}