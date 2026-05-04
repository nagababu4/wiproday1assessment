package com.demo.day7;

import java.util.Scanner;

public class PasswordStrength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name");
		String name=sc.nextLine();
		System.out.println("enter password");
		String password=sc.nextLine();
		boolean hasUpper=false;
		boolean haslower=false;
		boolean hasDigit=false;
		boolean hasSpecial=false;
		if(password.length()>=8)
		{
			for (int i=0;i<password.length();i++)
			{
			char ch=password.charAt(i);	
			if (Character.isUpperCase(ch))
				
			{
				hasUpper=true;
			}else if(Character.isLowerCase(ch)) {
				haslower=true;
				
			}
			else if(Character.isDigit(ch)) {
				hasDigit=true;
			}
			
			else
			{
				hasSpecial=true;
			}
				
			if(hasUpper && haslower && hasDigit && hasSpecial)
			{
				System.out.println("password is strong");
				
			}else
			{
				System.out.println("password is weak");
			}
			
			}
				
		}

	}
	}

