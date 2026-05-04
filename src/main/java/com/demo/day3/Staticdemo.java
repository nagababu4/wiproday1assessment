package com.demo.day3;

public class Staticdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Counter.stCount=190;
		System.out.println("stCount="=Counter.stCount);
		Counter c1=new Counter();
		c1.count=888;
	}
	
	class Counter{
		static in stCount;
		int count;
	}

}
