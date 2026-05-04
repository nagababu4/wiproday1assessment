package com.demo.day5;

import java.util.Scanner;

public class Paymentdemo {

	private static String mode;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Payment p;
		p=null;
		System.out.println("payment mode is:");
		double amount=sc.nextDouble();

		System.out.println("Enter payment amount:");
        double amount1 = sc.nextDouble();

        if (amount1 <= 0) {
            System.out.println("Invalid amount");
            return;

		if (mode.equalsIgnoreCase("CreditCard"))
		{
			p=new CreditCard(amount1);
		}
		else if(mode.equalsIgnoreCase("Upi")) {
			p=new Upi(amount1);
		}else {
			System.out.println("method is invalid");
			return;
		}

		
		System.out.println("Payment Mode: " + Payment.getpaymentMode());
        System.out.println("Amount: " + Payment.getAmount());
        System.out.println("Final Amount Payable: " + Payment.calAmount());
        }
	}
}
	


