package com.exceptionhandling;

import java.util.Scanner;

public class ArthemeticException3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a value");
		int a=sc.nextInt();
		System.out.println("enter b value");
		int b= sc.nextInt();
		//String s="null";
		String s=null;
		
		try {
			//System.out.println(s.charAt(0));
			System.out.println(a/b);
		}
		catch(NullPointerException ne) {
			System.err.println(ne.toString());
		}
		catch(ArithmeticException ae) {
			System.err.println("exception");
			ae.printStackTrace();
		
			System.out.println(ae.toString());
			System.out.println(ae.getMessage());
		}
		System.out.println("Grassfull termination");

	}

}
