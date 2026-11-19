package com.arrays;

public class TestArrDemo3 {
	public static void main(String[] args) {
		System.out.println("main method started");
		String[] names = { "naveen", "Mani", "Ram", "Madhu" };
		System.out.println(names[0]);
		System.out.println("++++++++++++++++++++");
		for (int i = 0; i < names.length; i++) {
			if (names[i].startsWith("M")) {
				System.out.println(names[i]);
			}
		}

		System.out.println("------------------");
		// for each or enhaced for loop
		for (String s : names) {
			// System.out.print(s+" ");

			if (s.startsWith("M")) {
				System.out.println(s);
			}
		}

	}
										
}
