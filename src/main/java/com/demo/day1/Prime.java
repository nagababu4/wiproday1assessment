package com.demo.day1;

import java.util.Scanner;

public class Prime {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int num =sc.nextInt();
		boolean isPrime=true;
		if(num<=1)
		{
			isPrime=false;
			
		}
		else {
			for(int i=2;i<num/2;i++)
			{
				if(num%i==0)
				{
					isPrime=false;
					break;
				}
			}
		}
		
		if(isPrime) {
			System.out.println(num+"is prime");
		}
		else {
			System.out.println(num+"is not a prime");
		}
	}
}
