package com.arrays;

public class ReverseArrList {

	public static void main(String[] args) {
		int[]numbers= {10,26,30,56,78};
		for(int i=0;i<numbers.length;i++) {
			System.out.print(numbers[i]+" ");
		}
		System.out.println();
		for(int i=numbers.length-1;i>=0;i--) {
			System.out.print(numbers[i]+" ");
		}
		

	}
}
