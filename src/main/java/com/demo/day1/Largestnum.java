package com.demo.day1;
import java.util.Scanner;
public class Largestnum {

	
	
	    public static void main(String[] args) {
	        Scanner sc=new Scanner(System.in);
	        System.out.println("enter value");
	        int n=sc.nextInt();
	        int[] arr=new int[n];
	        
	        
	        for (int i=0;i<n;i++)
	        {
	            arr[i]=sc.nextInt();
	            
	        }
	        int max=arr[0];
	        int pos=0;
	        for(int i=1;i<n;i++)
	        {
	            if(arr[i]>max){
	                max=arr[i];
	                pos=i;
	               
	            }
	        }
	         System.out.println("lastgest number"+max);
	                System.out.println("position "+ pos);
	    }
	}
