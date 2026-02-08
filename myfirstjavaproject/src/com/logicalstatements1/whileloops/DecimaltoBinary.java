package com.logicalstatements1.whileloops;

import java.util.Scanner;

public class DecimaltoBinary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		String sum="";
		int r=0;
		
//		while(n>0) {
//			r=n%2;
//			n=n/2;
//			sum=r+sum;
//			
//		}
		for(;n>0;) {
			r=n%2;
			n=n/2;
			sum=r+sum;
		}
		System.out.println(sum);

		sc.close();
	}

}
