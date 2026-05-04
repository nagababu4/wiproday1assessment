package com.demo.day1;
import java.util.Scanner;

public class ExamResultAttendence {

	
	    public static void main(String[] args) {
	       
	       Scanner scanner=new Scanner(System.in);
	       System.out.println("marks");
	       System.out.println("attendence");
	       int marks=scanner.nextInt();
	       int attendence=scanner.nextInt();
	       if ((marks>=50  &&  attendence>=75))
	       {
	           System.out.print("pass");
	       }
	       else
	       {
	           System.out.println("fail");
	       }
	    
	       scanner.close();
	    }
	}

