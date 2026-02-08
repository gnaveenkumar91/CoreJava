package com.languagefundamentalsmethods;

import java.util.Scanner;

public class TestDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your age");
		int age=sc.nextInt();
		System.out.println("age : " + age);
		
		System.out.println("enter your name");
		String name=sc.next();
		System.out.println("name : " + name);
		System.out.println("main method ended");
		
		

	}

}
