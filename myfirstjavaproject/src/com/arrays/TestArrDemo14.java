package com.arrays;

import java.util.Scanner;
//reverse array
public class TestArrDemo14 {
	
	static void reverseArray(int[] arr,int start,int end){
		int temp=0;
		while(start<end) {
			temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
			
		}
		
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number of rotations : ");
		int r=sc.nextInt();
		
		int[] arr= {1,2,3,4,5,6,7,8};
		
		System.out.println("before rotation : ");
		for(int a:arr) {
			System.out.print(a+ " ");
		}
		reverseArray(arr,  0, arr.length - 1);
		System.out.println("\n After rotation : ");
		for(int a:arr) {
			System.out.print(a+ " ");
		}
	}

}
