package com.exceptionhandling;

public class TestEx13 {

	public static void main(String[] args) {
		System.out.println("main method started");
		try {
			System.out.println("in try");
			//System.out.println(100 / 0);

			String s = null;
			System.out.println(s.length());

			System.out.println("Hello");
		} catch (ArithmeticException ae) {
			System.err.println("in catch ae");
			System.err.println(ae.toString());

		} catch (NullPointerException ne) {
			System.err.println("in catch ne");
		}
		System.out.println("main method ended");
		System.out.println("main method ended");

	}

}
