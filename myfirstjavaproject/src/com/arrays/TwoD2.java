package com.arrays;

public class TwoD2 {

	public static void main(String[] args) {
		int[][]numbers= {{1,2,3},{4,5,6},{7,8}};
		System.out.println(numbers);
//		for(int[] n1:numbers) {
//			for(int num:n1) {
//				System.out.print(num+" ");
//			}
//			System.out.println();
//			
//		}
		for(int i=0;i<numbers.length;i++) {
			for(int j=0;j<numbers[i].length;j++) {
				System.out.print(numbers[i][j]+ " ");
			}
			System.out.println();
		}

	}

}
