package com.exceptionhandling;

public class TestEx20 { 

	public static void main(String[] args) {
		System.out.println("main method started");
		try {
			System.out.println(10 / 0);

		} catch (Exception e) {
			System.err.println("in catch1");
			System.err.println(e.toString());
		} finally {
			System.out.println("finally1");
			try {
				System.out.println(10 / 0);
			} catch (Exception e) {
				System.err.println("in catch2");
			} finally {
				System.out.println("in finally2");
			}
		}
		System.out.println("main method ended");

	}

}
