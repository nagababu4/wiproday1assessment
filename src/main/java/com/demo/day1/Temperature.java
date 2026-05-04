package com.demo.day1;

import java.util.Scanner;

public class Temperature {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter temperature");
	int temp=sc.nextInt();
	if(temp>35)
	{
		System.out.println("very hot");
	}
	else if(temp>25)
	{
		System.out.println("Warm");
	}
	else if(temp>15)
	{
		System.out.println("cool");
	}
	else
	{
		System.out.println("cold");
	}
}
}
