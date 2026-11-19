package com.stringhandling;

import java.util.Scanner;

public class Palidrom {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a String");
		String s=sc.next();
		String rstr="";
		for(int i=0;i<s.length();i++) {
			char s1=s.charAt(i);
			rstr=s1+rstr;
			
		}
		System.out.println(rstr);//reversre string
		if(s.equals(rstr)) {
			System.out.println("palidrome");
		}else {
			System.out.println("Not Palindrome");
		}
		
		System.out.println("main method ended");
		
		sc.close();
	}

}
