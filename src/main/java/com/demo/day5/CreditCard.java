package com.demo.day5;

public class CreditCard implements Payment {

	
	 private double amount;
	 
	
	public CreditCard(double amount) {
		super();
		this.amount = amount;
	}

	

	@Override
	public String getpaymentMode() {
		// TODO Auto-generated method stub
		System.out.println("the payments");
		return "payments";
		
		
	}

	@Override
	public double getAmount() {
		// TODO Auto-generated method stub
		System.out.println("this is get amounts");
		return amount;
		
	}

	@Override
	public double calAmount() {
		double amount = 0;
		// TODO Auto-generated method stub
		System.out.println("amount get with tax");
		return amount+(amount*0.02);
		
	}

}
