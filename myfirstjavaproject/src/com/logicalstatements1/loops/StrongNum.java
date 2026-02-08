package com.logicalstatements1.loops;

import java.util.Scanner;
//145-->1!+4!+5!=1+24+120=145
public class StrongNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		
		int sum=0;
//		int temp=n;
		for(int i=n;i>0;i=i/10) {
			int digit=i%10;//145%10-->5-->14%10=4-->1%10=1
			//System.out.println(digit);
			int fact=1;
		for(int j=digit;j>=1;j--) {
			fact=fact*j;//1*5=5-->5*4=20-->20*3=60-->60*2=120-->120*1=120
			            //4*1=4-->4*3=12-->12*2=24-->24*1=24
			            //1*1=1
		 }
		sum=sum+fact;//0+120=120-->120+24=144-->144+1=145
		
		//System.out.println(fact);
		}
		
		//System.out.println(sum);
		if(sum==n) {
			System.out.println("strong number");
		}
		else {
			System.out.println("not");
		}

	}

}
