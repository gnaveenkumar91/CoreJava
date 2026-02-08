package com.arrays;

import java.util.Scanner;

public class Leaders {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter the size of array");
		int a = s.nextInt();
		int arr[] = new int[a];
		System.out.println("enter : " + a + " elements");

		for (int i = 0; i < arr.length; i++) {
			arr[i] = s.nextInt();

		}
		System.out.println("Array elements are:");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println("\n leaders in array");
		for (int i = 0; i < arr.length; i++) {

			boolean isLeader = true;

			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] >= arr[i]) {
					isLeader = false;
					break;
				}
			}
			if (isLeader) {
				System.out.print(arr[i] + " ");

			}

		}
		s.close();
	}

}
