package com.logicalstatements1.loops;

import java.util.Scanner;

//find factors of a given number
//input :6
//output : 1 2 3 = 6

/*input :14
output:1 2 7!=14*/ 
public class TestLpDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started");
//		int n=6;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		for (int i = 1; i <= n; i++) {
			/* 
			 *6 % 1==0 
			 *6 % 2==0 
			 *6 % 3==0 
			 *6 % 4==2 -->false 
			 *6 % 5==1-->false 
			 *6 % 6==0
			 */ 
			if(n%i==0) {
				System.out.println(i + " ");
			}

		}
		

	}

}
