package com.demo.day7;

import java.util.Scanner;

public class CreditMask {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter card number");
		String card=sc.nextLine();
		
		int length=card.length();
		String last=card.substring(	length-4);
		String mask=card.substring(0,length-4).replaceAll("[0-9]", "*");
		String masked=mask+last;
		
		System.out.println("masked card");
		System.out.println(masked);
	}

}
