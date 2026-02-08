package com.logicalstatements1.whileloops;

import java.util.Scanner;

public class ArmStrongNumS {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");//153
		int n=sc.nextInt();
		String strN=Integer.toString(n);
		int digitCount=strN.length();
		System.out.println(digitCount);
		int sum=0;
		int r=0;
		int temp=n;
		while(n!=0) {
			r=n%10;
			n=n/10;
			sum=(int) (sum+Math.pow(r, digitCount));
		}
		if(temp==sum) {
			System.out.println("armstrong number " );
		}
		else {
			System.out.println("not");
		}
      
	}

}
