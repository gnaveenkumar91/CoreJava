package com.logicalstatements1;

import java.util.Scanner;

public class TestElseIfDemo5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter age");
		int age = sc.nextInt();

		if (age < 0 || age > 100) {
			System.out.println("not possible to born");

		} else if ( age >= 60) {
			System.out.println("senior citizen");
		} else if (age >= 35) {
			System.out.println("middle age");
		} else if (age >= 19) {
			System.out.println("young");
		} else if ( age >= 12) {
			System.out.println("teens");
		} else if (age >= 5) {
			System.out.println("childrens");
		} else {
			System.out.println("kids");
		}

	}

}
