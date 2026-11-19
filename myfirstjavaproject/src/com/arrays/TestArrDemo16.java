package com.arrays;

import java.util.Scanner;
//array rotation  left to right
public class TestArrDemo16 {
static void rotationArrayLtoR(int[] arr, int r) {
	int s=0;
	int e=arr.length - 1;
	
	//1.Reverse of first halfArray based on r value
	reverseArray(arr,  s, r-1);
	
	//2.Reverse secondHalf Array based on r value
	reverseArray(arr, r, e);
	
	//3.Reverse the Given Array
	reverseArray(arr,  s, e);
		
	}
	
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
		rotationArrayLtoR(arr, r);
		
		System.out.println("\n After rotation : ");
		for(int a:arr) {
			System.out.print(a+ " ");
		}
	}

}