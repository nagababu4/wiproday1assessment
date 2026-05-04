package com.demo.day3;

public class Devoloper  extends Employee{
	
	
	public Devoloper(String name, double salary) {
		super(name, salary);
		
	}
	@Override
	public double calBonus()
	{
		return salary * 0.07;
	}
	

}
