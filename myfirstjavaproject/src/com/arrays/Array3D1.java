package com.arrays;

public class Array3D1 {

	public static void main(String[] args) {
		int[][][] arr = { { { 1, 2, 3, 7, 8, 9, 8, 7, 6 } }, { { 4, 5, 6 } } };
		for (int[][] a2 : arr) {
			for (int[] a1 : a2) {
				for (int a : a1) {
					System.out.print(a + " ");
				}
				System.out.println();
			}
			System.out.println();
		}

	}

}
