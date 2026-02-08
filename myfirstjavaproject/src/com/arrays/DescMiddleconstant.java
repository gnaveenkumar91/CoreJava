package com.arrays;

public class DescMiddleconstant {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6, 7 };// 3214765
		int n = arr.length;
		int mid = n / 2;

		reverse(arr, 0, mid - 1);

		reverse(arr, mid + 1, n - 1);

		for (int x : arr) {
			System.out.print(x + " ");
		}
	}

	public static void reverse(int[] arr, int start, int end) {
		
		while (start < end) {
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
		}
	}

}
