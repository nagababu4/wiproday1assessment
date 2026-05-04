package com.demo.day1;
import java.util.Scanner;
public class Linearsearch  {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no of elements");
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<arr.length;i++)
		{
			System.out.println("enter elements arr["+i+"]:");
			arr[i]=sc.nextInt();
			
		}
		System.out.println("Array elements");
		for (int i=0;i<n;i++)
		{
			System.out.println(arr[i]+" ");
			
		}
		boolean found=false;
		int element=sc.nextInt();
		System.out.println();
		System.out.println("enter element to search");
		for (int i=0;i<arr.length;i++)
		{
			if(arr[i]==element)
			{
				System.out.println("element found");
				found=true;
				break;
			}
			
		}
		if(found==false)
		{
			System.out.println("elements not found");
		}
			
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
