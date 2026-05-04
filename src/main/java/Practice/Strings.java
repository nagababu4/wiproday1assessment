package Practice;

import java.util.Scanner;

public class Strings {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter string");
	String name=sc.nextLine();
	//System.out.println(name.length());
	//String[] word=name.trim().split("\\s+");
	//System.out.println("no of words  "+word.length);
	/*
	 * String[] words=name.toLowerCase().split("//s+"); int count=0; for (String
	 * word:words) { if (name.equals("is")) { count++; } }
	 * System.out.println("occurance"+count);
	 */
	
	/*
	 * char ch=sc.next().charAt(0); int count=0; for (int i=0;i<name.length();i++) {
	 * if (name.charAt(i)==ch) { count++;
	 * 
	 * } }
	 * 
	 * 
	 * 
	 * System.out.println("occerence '"+ch+"':"+count);
	 * 
	 * 
	 * }
	 * 
	 * private static String charAt(int i) { // TODO Auto-generated method stub
	 * return null;
	 */
	
	/*
*/
	
	
	System.out.println(name.replaceAll( " ", "hi").trim());
}
}
