package com.demo.day1;
import java.util.Scanner;
public class EmpolyeeBonus {


	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter years of experience: ");
	        int years = sc.nextInt();

	        System.out.print("Enter salary: ");
	        double salary = sc.nextDouble();

	        double bonus = 0;

	        if (years >= 10) {
	            bonus = salary * 0.20;
	        } else if (years >= 5) {
	            bonus = salary * 0.10;
	        } else if (years >= 1) {
	            bonus = salary * 0.05;
	        } else {
	            bonus = 0;
	        }

	        System.out.println("Bonus amount: ₹" + bonus);
	        System.out.println("Total salary after bonus: ₹" + (salary + bonus));
	    }
	}


