package com.logicalstatements1.loops;

import java.util.Scanner;

public class ArmStrong {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a  number");
		int n=sc.nextInt();
		int sum=0;
		int temp=n;
		
		for(;temp!=0;) {
			int r=temp%10;
			sum=sum+r*r*r;
			temp=temp/10;
			
		}
		if(n==sum) {
			System.out.println("armstrong");
		}
		else {
			System.out.println("not");
		}
		
	}

}
