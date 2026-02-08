package com.arrays;

public class MinMax {

	public static void main(String[] args) {
		int[] numbers= {23,45,6,7,8,9,-2};
		int min=numbers[0];
		int max=numbers[0];
//		for(int n:numbers) {
//			if(n<min) {
//				min=n;
//			}else if(n>max) {
//				max=n;
//			}
//		}
		for(int i=0;i<numbers.length;i++) {
			if(numbers[i]<min) {
				min=numbers[i];
			}else if(numbers[i]>max) {
				max=numbers[i];
			}
		}
		System.out.println("minimum value " +min);
		System.out.println("maximum value " +max);

	}

}
