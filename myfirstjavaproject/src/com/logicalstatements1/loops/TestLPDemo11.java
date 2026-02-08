package com.logicalstatements1.loops;

import java.util.Scanner;

// Fibonacci Series : 0 1 1 2 3 5 8 13 21
public class TestLPDemo11 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int num=sc.nextInt();
		int n1 = 0;
		int n2 = 1;
		int n3 = 0;
		System.out.print(n1 + " " + n2 + " ");
		for (int i = 1; i <= num-2; i++) {
			n3=n1 + n2;
			System.out.print(n3 + " ");
			n1=n2;
			n2=n3;

		}

	}

}
