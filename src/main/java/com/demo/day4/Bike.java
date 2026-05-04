package com.demo.day4;

public class Bike implements Vechicle{

	

	@Override
	public String brand() {
		// TODO Auto-generated method stub
		System.out.println("FZ");
		
		
		return "Bike";
	}

	@Override
	public double dayPrice(int days) {
		// TODO Auto-generated method stub
		System.out.println("400 per day");
		return days * 400;
	}

}
