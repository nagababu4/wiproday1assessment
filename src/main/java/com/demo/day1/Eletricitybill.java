package com.demo.day1;

import java.util.Scanner;

public class Eletricitybill {
	public static void main(String[] args) {
	       
	       Scanner scanner=new Scanner(System.in);
	       System.out.println("units");
	       int units=scanner.nextInt();
	       if (units<100)
	       {
	           System.out.println(units*2+"total bill");
	           
	       }
	       else if(units>100)
	       {
	           System.out.println(units*3+"total bill");
	           
	       }
	       else
	       {
	           System.out.println(units*4+"total bill");
	       }
	    
	       scanner.close();
	    }
	
}
