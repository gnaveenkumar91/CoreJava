package com.logicalstatements1.loops;

import java.util.Scanner;

//WAP to find the given number is perfect or not..?
//6,28,496,8128
//perfect number-->sum of factors is equals to the given number
//input: 6
// output: 1+2+3=6-->perfect number-->true
public class TestLpDemo6 {
	

	public static void main(String args[]) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		boolean status = isPerfect(n);
		if (status) {
			System.out.println("the given number is perfect");
		} else {
			System.out.println("the given number is not perfect");
		}
		
	}
	static boolean isPerfect(int num) {
		boolean status = false;
		int sum = 0;
		for (int i = 1; i <= num / 2; i++) {
			if (num % i == 0) {
				sum = sum + i;
			}
		}
		if (sum == num) {
			status = true;
		}

		return status;
	}

}
