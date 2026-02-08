package com.logicalstatements1.whileloops;

import java.util.Scanner;

//121-->121
//343-->343

public class PalidromeNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");//123
		int n=sc.nextInt();
		int rev=0;
		int r=0;
		int temp=n;
		while(n!=0) {
			r=n%10;
			n=n/10;
			rev=rev*10+r;
		}
		System.out.println("reverse num " +rev);
		if(rev==temp) {
			System.out.println("It is a plindrome number");
		}
		else {
			System.out.println("It i NOT a palindrome num");
		}

	}

}
