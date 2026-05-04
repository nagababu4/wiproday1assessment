package com.demo.day3;

public class Employee {
	protected  String name;
	protected  double salary;
	protected  Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}
	
	public double calBonus()
	{
		return salary*0.05;
		
	}
	public void display()
	{
		System.out.println("employee Name:"+name);
		System.out.println("salary:"+salary);
		
	}
	
}
