package com.exceptionhandling;
//ArrayIndexOutOfBoundsException
public class TestEx8 {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[][] numbers = new int[2][3];
		try {
			for (int i = 0; i < numbers.length; i++) {
				for (int j = 0; j <= numbers[i].length; j++) {
					System.out.print(numbers[i][j] + " ");
				}
				System.out.println();

			}

		} catch (ArrayIndexOutOfBoundsException a) {
			System.err.println("in catch");
			System.err.println(a.toString());
		}

		System.out.println("main method ended");

	}

}
