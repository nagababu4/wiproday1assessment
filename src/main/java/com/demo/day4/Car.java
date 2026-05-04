package com.demo.day4;

public class Car implements Vechicle{

	

	@Override
	public String brand() {
		// TODO Auto-generated method stub
		System.out.println("Range Rover");
		
		return "Car" ;
	}

	@Override
	public double dayPrice(int days) {
		// TODO Auto-generated method stub
		System.out.println("1000 per day");
		return days * 1000;
	}
	
	
	
	
	
	
}
