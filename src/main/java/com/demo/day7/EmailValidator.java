package com.demo.day7;

import java.util.Scanner;

public class EmailValidator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		 
		Scanner sc=new Scanner(System.in);
		System.out.println("enter email");
		String email=sc.nextLine();
	
		Object com;
		if (email.contains("@") && email.contains(".com"))
		{
			System.out.println("email is valid");
		}
		else {
			System.out.println("email is not valid");
		}
	}

}
