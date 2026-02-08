package com.logicalstatements1;

import java.util.Scanner;

//nested if else
public class TestElseIfDemo6 {

	public static void main(String[] args) {
		System.out.println("main method");
		Scanner sc = new Scanner(System.in);
		System.out.println("did you complete the fee?");
		boolean isFeeCleard = sc.nextBoolean();

		if (isFeeCleard) {
			System.out.println("you are entering to the class room");
			System.out.println("did you attend the lab today ?");
			boolean didYouAttendToday=sc.nextBoolean();
			if(didYouAttendToday) {
				System.out.println("u will get recordings");
			}
			else {
				System.out.println("not recieve the recordings");
				System.out.println("from next time take the permission");
			}
         
		}
		else {
			System.out.println("contact hr team");
		}
	}

}
