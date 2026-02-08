package com.logicalstatements1.whileloops;

import java.util.Random;
import java.util.Scanner;

public class Random1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Random rd = new Random();
		System.out.println("scope of the number" );
		int n1 = sc.nextInt();
		int r=rd.nextInt(n1)+1;
		
		for (int i = 1; i <= 3; i++) {
			System.out.println("enter a number" );
			int n = sc.nextInt();
			if (n == r) {
				System.out.println("matched" );
				break;
			} else if (n > r) {
				System.out.println("number is high" );
			} else  {
				System.out.println("number is low" );
			}
			
		}

	}
}
