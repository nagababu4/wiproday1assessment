package com.demo.day4;
import java.util.Scanner;
public class Rentable {
		public static void main(String[] args)
		{
			Scanner sc=new Scanner(System.in);
			
			System.out.println("enter vechicle");
			String Type=sc.next();
			System.out.println("no of days");
			int days =sc.nextInt();
			Vechicle v;
			
			if (Type.equalsIgnoreCase("car"))
			{
				v=new Car();
				
			}else
			{
				v=new Bike();
			}
			
			System.out.println("vechicle name:"+v.brand());
			
			System.out.println("total price is:"+v.dayPrice(days));
			
			
		}
}
