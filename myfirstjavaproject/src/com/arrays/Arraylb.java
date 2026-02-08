package com.arrays;

public class Arraylb {

	public static void main(String[] args) {
		int[][] arr = { { 1, 2 }, { 2, 10 }, { 8, 9 }, { 1, 3 } };// 0 1 0 1
		for (int i = 0; i < arr.length; i++) {
			
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j]+" ");
			}

			System.out.println();
		}

	}

}
