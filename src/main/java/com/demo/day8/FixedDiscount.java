package com.demo.day8;

public class FixedDiscount implements Discount {
    private double amount;

    public FixedDiscount(double amount) {
        this.amount = amount;
    }

    public double apply(double totalAmount) {
        return Math.max(0, totalAmount - amount);
    }
}
