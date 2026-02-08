package com.logicalstatements1.loops;

public class BreakContinue {

	public static void main(String[] args) {
		for (int i = 0; i < 10; i++) {
			if (i == 5) {
				break;
			}
			System.out.println("hello " + i);
		}

		System.out.println("**********************");
		for (int i = 0; i < 10; i++) {
			if (i == 5) {
				continue;
			}
			System.out.println("Hello " + i);
		}

	}

}
