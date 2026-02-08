package com.exceptionhandling;

//StringIndexOutOfBoundsException
public class TestEx9 {

	public static void main(String[] args) {
		System.out.println("main method started");
		String s = "srikanth";// 8
		try {
			System.out.println(s.charAt(10));
		} catch (StringIndexOutOfBoundsException e) {
			System.err.println("in catch");
			System.err.println(e.toString());
		}

		int a = 10;
		int b = 20;
		int c = a + b;
		System.out.println(c);

		System.out.println("main method ended!!");

	}

}
