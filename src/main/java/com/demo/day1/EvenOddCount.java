package com.demo.day1;

import java.util.Scanner;

public class EvenOddCount {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	  {
		    int arr[]={1,2,3,4,5,6,7,8,9,10};
		    int evencount=0;
		    int oddcount=0;
		    for(int i=0;i<arr.length;i++)
		    {
		        if(arr[i]%2==0)
		        {
		         evencount++;   
		        }
		        else{
		            oddcount++;
		        }
		        
		    }
		        System.out.println("even numbers count    "+evencount);
		        System.out.println("odd numbers count  "+oddcount);
		        
	  }
}
}

		    
		    
		
