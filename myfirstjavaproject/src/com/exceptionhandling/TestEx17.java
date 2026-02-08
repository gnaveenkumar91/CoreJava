package com.exceptionhandling;

public class TestEx17 {

	public static void main(String[] args) {
		System.out.println("main method stated");
		try {
			System.out.println(10/0);
			//return;
		}
		catch(ArithmeticException e) {
			System.err.println("in catch");
			System.out.println(e.toString());
			return;
		}
		
		System.out.println("main method ended");
		

	}

}
