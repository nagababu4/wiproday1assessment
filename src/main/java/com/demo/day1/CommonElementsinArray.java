package com.demo.day1;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;

public class CommonElementsinArray {


	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	    
	        System.out.print("Enter elements for the first array (separated by spaces): ");
	        String[] input1 = scanner.nextLine().split("\\s+");
	        
	         System.out.print("Enter elements for the second array (separated by spaces): ");
	        String[] input2 = scanner.nextLine().split("\\s+");

	   
	        Set<String> set1 = new HashSet<>(Arrays.asList(input1));
	        Set<String> commonElements = new HashSet<>();

	        for (String element : input2) {
	            if (set1.contains(element)) {
	                commonElements.add(element);
	            }
	        }

	      
	        if (commonElements.isEmpty()) {
	            System.out.println("No common elements found.");
	        } else {
	            System.out.println("Common elements: " + commonElements);
	        }

	        scanner.close();
	    }
	}


