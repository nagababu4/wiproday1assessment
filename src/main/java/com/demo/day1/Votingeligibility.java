package com.demo.day1;

import java.util.Scanner;

public class Votingeligibility {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter age");
	int age=sc.nextInt();
	if(age>18)
	{
		System.out.println("eligible ");
		
	}
	else if(age>=100)
	{
		System.out.println("Invalid");
		
	}
	else
	{
		System.out.println("not eligible");
	}
	
	
}
}
