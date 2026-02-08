package com.arrays;

public class BubleSort {

	public static void main(String[] args) {
		System.out.println("before sorting");
		int[] arr = { 10, 4, 6, 20, 67, 89 };
		int temp = 0;
		for (int a : arr) {
			System.out.print(a + " ");
		}
		System.out.println();
		System.out.println("After Sorting");
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length - i - 1; j++) {
				if (arr[j + 1] < arr[j]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;

				}

			}

		}
		for(int a:arr) {
			System.out.print(a+" ");
		}

	}

}
