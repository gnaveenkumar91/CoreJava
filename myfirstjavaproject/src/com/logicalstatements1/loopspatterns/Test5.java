package com.logicalstatements1.loopspatterns;

public class Test5 {

	public static void main(String[] args) {
		System.out.println("main method started");
		for (int i = 1; i <= 6; i++) {
			// spaces
			for (int j = 6; j > i; j--) {
				System.out.print(" ");
			}
			// stars
			for (int k = 1; k <= i; k++) {
				//System.out.print("*");
				System.out.print("* ");
			}
			System.out.println();

		}
	}

}
