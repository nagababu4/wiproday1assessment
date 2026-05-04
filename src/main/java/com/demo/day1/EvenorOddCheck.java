package com.demo.day1;
import java.util.Scanner;

public class EvenorOddCheck {
	
	    public static void main(String[] args) {
	       
	       Scanner scanner=new Scanner(System.in);
	       System.out.println("number");
	       int num=scanner.nextInt();
	       switch (num%2)
	       {
	           case 0:
	               System.out.println("even");
	               break;
	            case 1:
	                System.out.println("odd");
	                break;
	       }
	       if(num==0)
	       {
	    	   System.out.println("zero");
	       
	       scanner.close();
	    }
	}
}
