package com.logicalstatements1.loops;

import java.util.Scanner;

public class TestLPDemo14 {
	static boolean isPrime(int n) {
		boolean stutas = true;
		if (n == 1) {
			stutas = false;
		} else {             
			for (int j = 2; j <= n / 2; j++) {
				if (n % j == 0) {   
					stutas = false;
					break;
				}

			}
		}
		return stutas;
	}

	void main() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a num to check prime or not");
		int n = sc.nextInt();
		
		boolean stutas = isPrime(n);
		
			if (stutas) {
				System.out.println("prime number");
			} else {
				System.out.println("not prime number");
			}
		
		sc.close();
	}

}
