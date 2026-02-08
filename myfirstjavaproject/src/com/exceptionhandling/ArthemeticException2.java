package com.exceptionhandling;

import java.util.Scanner;

public class ArthemeticException2 {

	public static void main(String[] args) {
		System.out.println("main method statrted");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number : ");
		int a = sc.nextInt();

		System.out.println("enter b number");
		int b = sc.nextInt();
		try {
			System.out.println("in try");
			System.out.println(a / b);
		} catch (ArithmeticException ae) {
			System.err.println("in catch");
			ae.printStackTrace();
			
		}
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("main method ended");
	}

}
