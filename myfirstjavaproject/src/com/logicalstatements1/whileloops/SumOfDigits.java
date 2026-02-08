package com.logicalstatements1.whileloops;
//sum of the given number
//input:234
//output:9
import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");//123
		int n=sc.nextInt();
		
		int sum=0;
		int r=0;
		while( n!=0 ) {
			r=n%10;//123%10-->3,12%10-->2,1%10-->1
			n=n/10;//123/10-->12,1,0
			sum=sum+r;//0+3-->3+2-->5+1=6
			
		}
		System.out.println("sumof digits " +sum);

	}

}
