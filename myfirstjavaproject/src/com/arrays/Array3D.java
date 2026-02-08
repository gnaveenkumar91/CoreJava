package com.arrays;

public class Array3D {

	public static void main(String[] args) {
		int[][][] num = new int[2][2][2];//0 1 -->0 1--->0 1
		System.out.println(num.length);//2
		System.out.println(num[0].length);//2
		System.out.println(num[0][0].length);//2
		num[0][0][0] = 10;
		num[0][0][1] = 20;

		num[0][1][1] = 40;

		num[0][1][0] = 50;
		num[0][1][0] = 60;
//
//		for (int i = 0; i < num.length; i++) {
//			for (int j = 0; j < num[i].length; j++) {
//				for (int k = 0; k < num[i][j].length; k++) {
//					System.out.print(num[i][j][k] + " ");
//
//				}
//				System.out.println();
//			}
//			System.out.println();
//		}

		for(int[][]a2:num) {
			for(int[]a1:a2) {
				for(int a:a1) {
					System.out.print(a + " ");
				}
				System.out.println();
			}
			System.out.println();
		}
	}

}
