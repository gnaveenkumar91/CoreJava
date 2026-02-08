package com.exceptionhandling;

public class TestEx18 {

	public static void main(String[] args) {
		System.out.println("main method started");
		try {
		System.out.println(10/0);
		}
		catch(Exception e) {
			System.out.println(e.toString());
			//return;
		}
		finally {
			System.out.println("finally");
		}
		System.out.println("main method ended");

	}

}
