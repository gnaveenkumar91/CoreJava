package com.logicalstatements1;

import java.util.Scanner;

public class TestIfElseDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner Sc=new Scanner(System.in);
		System.out.println("enter age : ");
		int age=Sc.nextInt();
		
		if(age >= 18) {
			System.out.println("you are eligible for voting");
			System.out.println("you are eligible for driving");
			
		}
		else {
			System.out.println("not eligible");
		}
	
	System.out.println("main method ended");
	}
}
