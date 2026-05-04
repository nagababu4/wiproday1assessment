package com.demo.day1;
import java.util.Scanner;
public class ArrayRotation {


	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter array size: ");
	        int n = sc.nextInt();

	        int[] arr = new int[n];
	        int[] rotated = new int[n];

	        System.out.println("Enter array elements:");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        System.out.print("Enter k value: ");
	        int k = sc.nextInt();

	        k = k % n; 

	        int index = 0;

	        for (int i = k; i < n; i++) {
	            rotated[index++] = arr[i];
	        }

	        for (int i = 0; i < k; i++) {
	            rotated[index++] = arr[i];
	        }

	        System.out.println("Array after left rotation:");
	        for (int i = 0; i < n; i++) {
	            System.out.print(rotated[i] + " ");
	        }
	    }
	}
	


