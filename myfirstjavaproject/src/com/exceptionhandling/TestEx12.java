package com.exceptionhandling;
//InputMismatchException--->java.util
import java.util.Scanner;

public class TestEx12 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		

		try {
			System.out.println("enter a age : ");
			int  s = sc.nextInt();
		} catch (Exception e) {
			System.err.println("in catch");
			System.err.println(e.toString());
			sc.nextLine();
		}
//		
		System.out.println("enter a name : ");
		String s=sc.next();

		try {
			System.out.println(s.charAt(5));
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
