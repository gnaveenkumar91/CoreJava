package com.arrays;

public class SeletionSort {

	public static void main(String[] args) {
		int[] arr= {5,6,4,7,1,2};
		int temp=0;
		for(int i=0;i<arr.length;i++) {
			int min=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[min]) {
					min=j;
					
				}
			}
			temp=arr[i];
			arr[i]=arr[min];
			arr[min]=temp;
		}
		for(int a:arr) {
			System.out.print(a+" ");
		}

	}

}
