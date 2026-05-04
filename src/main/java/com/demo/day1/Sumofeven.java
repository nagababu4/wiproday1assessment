package com.demo.day1;

public class Sumofeven {
public static void main(String[] args) {
	int num=50;
	int sum=0;
	while(num<=80)
	{
		if(num%2==0)
		{
			sum=sum+num;
		}
		num++;
	}
	System.out.println("sum"+sum);
}
}
