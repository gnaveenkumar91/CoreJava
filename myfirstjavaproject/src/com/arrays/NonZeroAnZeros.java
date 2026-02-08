package com.arrays;

public class NonZeroAnZeros {

	public static void main(String[] args) {
		int[] arr = { 5, 0, 3, 7, 0, 10, 0 };
		//int idx=0;
		int j=0;
		for (int i = 0; i < arr.length; i++) {
			
//			if (arr[i] != 0) {
//				arr[idx]=arr[i];
//				idx++;
//
//			}
			
			if(arr[i]!=0) {
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j++;
			}
		}
//		while(idx<arr.length) {
//			arr[idx]=0;
//			idx++;
//		}
		for (int a : arr) {
			System.out.print(a+" ");
		}
	}

}


