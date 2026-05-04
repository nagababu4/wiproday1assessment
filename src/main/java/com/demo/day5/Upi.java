package com.demo.day5;

public class Upi implements Payment
{

	 private double amount;
	 
	public Upi(double amount) {
		super();
		this.amount = amount;
	}

	public String getpaymentMode() {
		// TODO Auto-generated method stub
		System.out.println("the payments");
		return "payment";
		
	}

	@Override
	public double getAmount() {
		// TODO Auto-generated method stub
		System.out.println("this is get amounts");
		return amount;
	}

	@Override
	public double calAmount() {
		// TODO Auto-generated method stubSyso
		System.out.println("this calamount");
		return calAmount();
		
	}

}
