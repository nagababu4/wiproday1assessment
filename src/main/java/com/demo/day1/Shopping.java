package com.demo.day1;
import java.util.Scanner;
public class Shopping {

	
	
	    public static void main(String[] args) {
	       
	       Scanner scanner=new Scanner(System.in);
	       System.out.println("amount");
	       int amount=scanner.nextInt();
	       if (amount>=5000)
	       {
	           int discount=amount*30/100;
	           
	           System.out.print(discount+"total discount");
	           
	       }
	       if (amount>=3000)
	       {
	           int discount1=amount*20/100;
	           
	           System.out.print(discount1+"total discount");
	          
	       }
	       if (amount>=1000)
	       {
	           int discount2=amount*10/100;
	           
	           System.out.print(discount2+"total discount");
	       }
	       if (amount<1000)
	       {
	           
	           
	           System.out.print("no discount");
	       }
	       
	    
	       scanner.close();
	    }
	}


