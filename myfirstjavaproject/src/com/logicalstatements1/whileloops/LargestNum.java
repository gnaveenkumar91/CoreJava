package com.logicalstatements1.whileloops;

import java.util.Scanner;

public class LargestNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		int largest = 0;
		int digit;
		while (n > 0) {
			digit = n % 10;
			n = n / 10;
			if (digit > largest) {
				largest = digit;
			}

		}
		System.out.println("largest number : " + largest);

	}

}
