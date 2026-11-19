package com.arrays;
//selection sort

public class TestArrDemo13 {
	

	public static void main(String[] args) {
		System.out.println("main method started");

		int[] arr = { 10, 20, 3, 4, 12, 2 };
		int temp = 0;
		System.out.println("-----------before sorting------------");

		for (int a : arr) {
			System.out.print(a + " ");
		}
       System.out.println();
		for (int i = 0; i < arr.length; i++) {
			int minIndex = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[minIndex]) {
					minIndex = j;
				}
			}
			temp = arr[i];
			arr[i] = arr[minIndex];
			arr[minIndex] = temp;
		}
		System.out.println("-----------after sorting------------");
		for (int a : arr) {
			System.out.print(a + " ");
		}

	}

}
