package com.demo.day7;

import java.util.Scanner;

public class Urlshot {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter url");
	String url=sc.nextLine();
	String slug=url.toLowerCase();
	slug = slug.replaceAll("[^a-z0-9\\s]", "");
slug=slug.trim().replaceAll("\\s+", "-");
System.out.println("url");
System.out.println(slug);

}

}
