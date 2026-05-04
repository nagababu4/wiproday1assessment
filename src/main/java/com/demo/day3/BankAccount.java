package com.demo.day3;

import java.util.Scanner;

public class BankAccount extends Bank1 {
	public BankAccount() {
		super(getAccountno(), accountName, getBalance(), type);
		
	}
	Bank1 account = new Bank1(accountno, type, balance, type);
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("create account");
		System.out.println("account no");
		String accountno=sc.nextLine();
		
		System.out.println("account holder namer");
		String name=sc.nextLine();
		System.out.println("initia balance");
		double balance=sc.nextDouble(); 
		sc.nextLine();
		System.out.println("account type");
		String type=sc.nextLine();
		BankAccount account=new BankAccount();
		account.displayAccount();
		
		System.out.println("enter amount to deposit");
		double depositAmount=sc.nextDouble();
		if (account.deposit(depositAmount)) {
			System.out.println("deposit succsful"+account.getBalance());
		}else {
				System.out.println("deposit fail max deposit is 50k");
			
			}
			System.out.println("enter amount");
			double withdrawAmount=sc.nextDouble();
			if(account.withdraw(withdrawAmount)) {
				System.out.println("withdraw successful"+account.getBalance());
				
			}
			else {
				System.out.println("insufficent balance min balnce 1000");
			}
				
			}
	
	}

