package com.arrays;

//when array is already in sorting order
public class BubbleSort1 {

	public static void main(String[] args) {
		int[] num = { 1, 2, 3, 4 };
		int temp = 0;
		System.out.println("Before sorting");
		for (int n : num) {
			System.out.print(n + " ");
		}
		System.out.println();
		System.out.println("After Sorting");
		for (int i = 0; i < num.length; i++) {
			boolean stutas = false;
			for (int j = 0; j < num.length - i - 1; j++) {
				if (num[j + 1] < num[j]) {
					temp = num[j];
					num[j] = num[j + 1];
					num[j + 1] = temp;
					stutas = true;
				}
				if (!stutas) {
					break;
				}

			}
		}
		for (int n1 : num) {
			System.out.print(n1 + " ");
		}

	}

}
