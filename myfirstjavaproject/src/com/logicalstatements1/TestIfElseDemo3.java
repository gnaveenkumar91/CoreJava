package com.logicalstatements1;

import java.util.Scanner;

public class TestIfElseDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner Sc = new Scanner(System.in);
		System.out.println("enter age : ");
		int age = Sc.nextInt();

		if (age >= 18)
//if we didnot mention any curly braces only one statement will execute in if and else statement 
			System.out.println("you are eligible for voting");
//if we have multiple values then we should mention curly braces otherwise will get the CE
//		    System.out.println("you are eligible for voting");

		else
			System.out.println("you are eligible for driving");
		System.out.println("Hello");
		System.out.println("How are you !!");
		System.out.println("main method ended");

	}

}
