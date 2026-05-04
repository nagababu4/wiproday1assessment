package com.demo.day3;

public class Manager extends Employee {
	
	public Manager(String name, double salary) {
		super(name, salary);
		
	}
	
	@Override
	public double calBonus()
	{
		return salary * 0.10;
		
	}
	
}
