package com.operators;

public class TestOpDemo14 {

	public static void main(String[] args) {
		int a=10;
		int b=20;
		int c=30;
		
		int max=0;
		
		max=(a>b)?(a>c?a:c):(b>c?b:c);//wap 4 variables
		System.out.println("max value : " + max);
	}

}
