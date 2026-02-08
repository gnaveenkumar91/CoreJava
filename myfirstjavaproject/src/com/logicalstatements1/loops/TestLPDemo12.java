package com.logicalstatements1.loops;
//WAP to swap numbers using temp & without using temp ..
public class TestLPDemo12 {

	public static void main(String[] args) {
		int x=10;
		int y=20;
		x=x+y;//30
		y=x-y;//30-20=10
		x=x-y;//30-10=20
		System.out.println(" x value " + x);
		System.out.println(" y value " + y);
		int a=10;
		int b=20;
		int temp=0;
		temp=a;
		a=b;
		b=temp;
		System.out.println(" a value " + a);
		System.out.println(" b value " + b);

	}

}
