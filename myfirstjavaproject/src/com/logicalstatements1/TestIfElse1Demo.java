package com.logicalstatements1;

import java.util.Scanner;

//if else
public class TestIfElse1Demo {

	public static void main(String[] args) {
		System.out.println("main method started!!!!!!!!");
		Scanner Sc=new Scanner(System.in);
		System.out.println("enter time : ");
		int time=Sc.nextInt();
		if(time <= 8) {
		System.out.println("hello good morning");
		System.out.println("hello good evening");
		}
		System.out.println("hello good afternoon");
	    System.out.println("main method ended");

	}

}
