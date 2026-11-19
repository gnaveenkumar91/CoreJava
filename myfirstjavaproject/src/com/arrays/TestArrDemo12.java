package com.arrays;

//bubble sort
public class TestArrDemo12 {

	public static void main(String[] args) {
		//int[] arr = { 10, 20, 3, 4, 5, 1 };
		 int[] arr= {1,2,3,4,5};
		System.out.println("----before sortig-----");

		for (int a : arr) {
			System.out.print(a + " ");
		}
		System.out.println();
		System.out.println("----after sorting-----");
		int temp = 0;
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			boolean swapped = false;
			for (int j = 0; j < arr.length - i - 1; j++) {
				if (arr[j + 1] < arr[j]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					swapped = true;

				}
			}
			count++;
			if (!swapped) {

				break;
			}
		}

		System.out.println("count : " + count);

		for (int a : arr) {
			System.out.print(a + " ");
		}

	}

}
