package com.demo.day1;
import java.util.Scanner;
public class EcommerceDiscount {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of products: ");
	        int n = sc.nextInt();

	        double[] prices = new double[n];

	        System.out.println("Enter product prices:");
	        for (int i = 0; i < n; i++) {
	            prices[i] = sc.nextDouble();
	        }

	        System.out.println("Prices after 10% discount:");
	        for (int i = 0; i < n; i++) {
	            double discountedPrice = prices[i] - (prices[i] * 0.10);
	            System.out.println(discountedPrice);
	        }
	    }
	
}
