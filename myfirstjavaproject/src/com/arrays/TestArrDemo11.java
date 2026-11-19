package com.arrays;

public class TestArrDemo11 {

	public static void main(String[] args) {
		int[][] numbers= {{1,2,9},{4,5,6},{7,9}};
		
		for(int i=0;i<numbers.length;i++) {
			for(int j=0;j<numbers[i].length;j++) {
				System.out.print(numbers[i][j]+" ");
			}
			System.out.println();
		}
		
		
		
//		for(int num[]:numbers) {
//			for(int n:num) {
//				System.out.print(n+" ");
//			}
//			System.out.println();
//		}

	}

}
