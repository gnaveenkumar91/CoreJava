package com.exceptionhandling;

import java.util.Scanner;
//throw keyword-->used to throwing the execeptions explicitly instead of jvm 
public class TestExCh30 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		int a = sc.nextInt();
		
		System.out.println("enter b value");
		int b = sc.nextInt();
		
		if(b!=0) {
			System.out.println(a/b);
		}else {
			throw new ArithmeticException("Are o aree 0's send cheyaku bey");
			//System.out.println();//Unreachable code
		}
		System.out.println("main method ended");

	}
	
}
