package com.exceptionhandling;

import java.util.Scanner;

//StringIndexOutOfBoundsException
public class TestEx10 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a name : ");
		String s = sc.next();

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
		sc.close();

	}

}
