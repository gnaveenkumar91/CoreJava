package com.stringhandling;

import java.util.Scanner;

//String reverse
//Palindrome or not
public class TestStrDemo8 {

	public static void main(String[] args)  {
		System.out.println("main emthod started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s=sc.next();//java-->avaj-->0 1 2 3
		String rstr="";
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
		
			rstr=c+rstr;//avaj
			
		}
		System.out.println("Reverse String of Given String is : " +rstr);
		if(s.equalsIgnoreCase(rstr)) {
			System.out.println("The Given string is Palindrome");
		}
		else {
			System.out.println("The Given String is NOT palindrome");
		}
		
		System.out.println("main method ended");

	}

}
