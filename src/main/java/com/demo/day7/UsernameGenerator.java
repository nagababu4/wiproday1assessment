package com.demo.day7;

import java.util.Scanner;

public class UsernameGenerator {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name");
		String name=sc.nextLine();
		String[] part=name.split("\\s+");
		String user=part[0].toLowerCase()+"."+part[part.length-1].toLowerCase();
		System.out.println("genrated usernamse");
		System.out.println(user);
	
		
	}

}
