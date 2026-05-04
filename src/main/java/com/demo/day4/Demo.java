package com.demo.day4;
import java.util.Scanner;

public class Demo {
  public static  void main(String[] args)
  {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("enter string");
	  String str1=sc.nextLine();
	  StringBuffer sb1=new StringBuffer(str1);
	  sb1.reverse();
	  System.out.println(sb1);
	  if (str1.equals(sb1.toString()))
	  {
	  System.out.println("Given string  is Palindrom");
	  
	  
  }
	  else {
		  System.out.println("given string is not a palendrom");
	  }
}
}
