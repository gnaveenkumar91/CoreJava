package com.exceptionhandling;

public class TestEx21 {
	void method1() {
		return;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		try {
			System.out.println("in try");
			return;
			//System.out.println(10/0);
		} catch (Exception e) {
			System.err.println("in catch");
			System.err.println(e.getMessage());
		}finally {
			System.out.println("in finally");
		}
		System.out.println("main method ended");
	}

}
