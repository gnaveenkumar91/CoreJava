package com.logicalstatements1.loops;

import java.util.Scanner;

//factorial of given number
//input =5
//output = 5*4*3*2*1=120
public class TestLpDemo8 {
	static int findFactorial(int n){
		int fact=1;
		for(int i=n;i>=1;i--) {
			fact=fact*i;//5*4=20*3=60*2=120*1=120
		}
		return fact;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		int factialNum=findFactorial(n);
		System.out.println("factorial num is : " + factialNum);
		
		sc.close();

	}

}
