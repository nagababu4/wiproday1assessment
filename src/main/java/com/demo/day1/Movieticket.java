package com.demo.day1;
import java.util.Scanner;
public class Movieticket {

	
	    public static void main(String[] args) {
	       
	       Scanner scanner=new Scanner(System.in);
	       System.out.println("age");
	       int age=scanner.nextInt();
	       if (age<12)
	       System.out.print("price is 100");
	       else if (age>12 && age<60)
	       System.out.print("price is 200");
	       else if (age>60)
	       System.out.print("price is 120");
	       
	       scanner.close();
	    }
	}

