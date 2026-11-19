package com.exceptionhandling;

public class TestEx16 {

	public static void main(String[] args) {
		System.out.println("main method started");
		try {
		//System.out.println(10/0);
		String s="AmmaBangaruThalli";
		System.out.println(s.length());
		System.out.println(s.charAt(19));
		}catch( NullPointerException | ArithmeticException | StringIndexOutOfBoundsException  e) {
			System.err.println(e.toString());
		}
		System.out.println("main method ended");

	}

}
