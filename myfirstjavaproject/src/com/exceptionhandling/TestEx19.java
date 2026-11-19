package com.exceptionhandling;

public class TestEx19 {

	public static void main(String[] args) {
		System.out.println("main method started");
		try {
			System.out.println(10 / 0);
		} catch (Exception e) {
			System.err.println(e.toString());
			System.err.println("in catch");
			System.exit(0); // stop the finally block execution
		} 
		finally {
			//System.exit(0);
			System.out.println("finally");
		}
		System.out.println("main method ended");

	}

}
