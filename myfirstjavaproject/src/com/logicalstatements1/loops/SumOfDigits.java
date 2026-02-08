package com.logicalstatements1.loops;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		System.out.println("main method");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		int r=0;
		
		while(n>0) {
			r=n%10;
			n=n/10;
			sum=sum+n;
		}
		System.out.println(sum);

	}

}
