package com.operators;

import java.util.Scanner;

//ternary op
// 
public class TestOPDemo11 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a value : ");
		int a=sc.nextInt();
		
		System.out.println("enter b value : ");
		int b=sc.nextInt();
		
		int max=0;
		 max=a > b ? a : b;//int values
		System.out.println("max value is : " + max);

	}

}
