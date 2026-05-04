package com.demo.day1;
import java.util.Scanner;
public class Binarysearch {


	    public static void main(String[] args) {
	        int arr[]={1,2,3,4,5,6,7};
	        Scanner sc=new Scanner(System.in);
	        System.out.println("elemet");
	        int element=sc.nextInt();
	        int low=0;
	        int high=arr.length-1;
	        boolean found=false;
	        while(low<=high)
	        {
	            int mid=(low+high)/2;
	            if (arr[mid]==element)
	            {
	                System.out.println("element found");
	                found=true;
	                break;
	                
	            }
	            else if(element<arr[mid])
	            {
	                high=mid-1;
	            }else
	            low=mid+1;
	            
	            
	        }
	        if (!found)
	        {
	            System.out.println("element not found");
	        }
	        
	        
	    }
	}
