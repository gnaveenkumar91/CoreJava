package com.logicalstatements1.whileloops;

import java.util.Scanner;

public class SumOfDigitsMethod {
	static int findSumDigit(int n){
		int sum=0;
		int r=0;
		while(n!=0) {
			r=n%10;
			n=n/10;
			sum=sum+r;
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");//123
		int n=sc.nextInt();
		int sum=findSumDigit(n);
		System.out.println("sum of the digits " + sum);

	}

}
