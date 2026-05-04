package com.demo.day5;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculatorTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		System.out.println("Before -it will exicuted only once - Before the excwtion of all the test  cases");
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	System.out.println("After all -It will be get exicuted only once - after all the text caese get exicuted");
	}
	private com.demo.day5.Calculator calc;

	public void Calculator() {
		
	}
	@BeforeEach
	void setUp() throws Exception {
    Calculator calc =new Calculator(20,20);
    System.out.println("Before each");
	}

	@AfterEach
	void tearDown() throws Exception {
		System.out.println("Ater each");
		calc=null;
	}

	@Test
	void testAdd() {
		int expected =50;
		int actual=calc.add();
		assertEquals(expected,actual);
		
	}

	@Test
	void testMultiply() {
		int expected =600;
		int actual=calc.multiply();
		assertEquals(expected,actual);
		fail("Not yet implemented");
	}
	@Test
	void testMultiplyNegative1()
	{
		calc.setOperand1(-100);
		int expected=-1;
		int actual=calc.multiply();
		assertEquals(expected,actual);
				
	}

	@Test
	void testMultiplyBothNegative1()
	{
		calc.setOperand1(-100);
		calc.setOperand2(-20);
		int expected=-1;
		int actual=calc.multiply();
		assertEquals(expected,actual);
	
	
		
	}
	
	}
