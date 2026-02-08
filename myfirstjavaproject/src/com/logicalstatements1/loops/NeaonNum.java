package com.logicalstatements1.loops;

import java.util.Scanner;
//9=9*9=81-->8+1=9
public class NeaonNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a  number");
		int n = sc.nextInt();
		int sum = 0;

		int square = n * n;
		for (; square > 0;) {

			sum += square % 10;
			square /= 10;

		}
		if (sum == n) {
			System.out.println("nean num");
		} else {
			System.out.println("not");
		}

	}
}
