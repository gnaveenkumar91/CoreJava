package com.logicalstatements1.whileloops;
//wap to print reverse num of the given num
import java.util.Scanner;

public class ReverseNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");//123
		int n=sc.nextInt();
		int rev=0;
		int r=0;
		while(n!=0) {
			r=n%10;
			n=n/10;
			rev=r+rev*10;
			
		}
		System.out.println(rev);

	}

}
