package com.demo.day1;

import java.util.Scanner;

public class StudentGradeSystem {
	
	

		    public static void main(String[] args) {
		       
		       Scanner scanner=new Scanner(System.in);
		       System.out.println("what is your marks");
		       int score=scanner.nextInt();
		       if(score>=90)
		       {
		           System.out.println("first calss  A");
		           
		       }
		       else if(75<score)
		       {
		           System.out.println("second class  B");
		       }
		       else if(50 <score)
		       {
		           System.out.println("third class  C");
		           
		       }
		       else 
		       {
		           System.out.println("Fail");
		       }
		    }
		
		
		
		
		
		
		
	}

