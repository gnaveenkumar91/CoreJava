package com.exceptionhandling;

import java.util.Scanner;
//custum exceptions
public class TestExCh31 {

	public static void main(String[] args) throws InvalidAgeException {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a age");
		 int age=sc.nextInt();
		 if(age>=18) {
			 System.out.println("you are eligible for voting and driving");
		 }else {
			throw new InvalidAgeException("You dont have proper age"); 
		 }
		System.out.println("main method ended");

	}

}
