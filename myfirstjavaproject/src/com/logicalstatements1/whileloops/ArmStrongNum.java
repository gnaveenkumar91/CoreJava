package com.logicalstatements1.whileloops;
//armstrong --> narcisistic numberr
//equals the sum of its digits raised to  the power of the total num of digits
import java.util.Scanner;
//153-->1^3+5^3+3^3=1+125+9=153
//370,371

public class ArmStrongNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");//153
		int n=sc.nextInt();
		int sum=0;
		int r=0;
		int temp=n;
		while(n!=0) {
			r=n%10;
			n=n/10;
			sum=sum+r*r*r;
		}
		if(sum==temp) {
			System.out.println("it is arm strong");
		}
		else {
			System.out.println("it is not srm strong");
		}

	}
	

}
