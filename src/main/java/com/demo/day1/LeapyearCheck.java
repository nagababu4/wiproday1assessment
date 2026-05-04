package com.demo.day1;

import java.util.Scanner;

public class LeapyearCheck {
	
	    public static void main(String[] args) {
	      Scanner sc=new Scanner(System.in);
	      System.out.println("enter year");
	      int a=sc.nextInt();
	        if (a%4==0 )
	        {
	            System.out.println(a+" is leap year");
	        }
	        else
	        {
	            System.out.println(a+" is not a leap year");
	        }
	        
	        

	    }
	}
}
