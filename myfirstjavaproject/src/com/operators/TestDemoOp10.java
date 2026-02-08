package com.operators;
//bitwise op
//shift op
//left or right shift
//<< >> >>>

public class TestDemoOp10 {

	public static void main(String[] args) {
		
		System.out.println("main method");
		int a=87;
		int b=2;
		System.out.println(a << b);//348
		System.out.println(a >> b);//21
		int i=325;
		int j=3;
		System.out.println(i << j);//2600
		//System.out.println(i <<< j);//Syntax error on token "<", delete this token
		System.out.println(i >> j);//40
		System.out.println(i >>> j);//40
		

	}

}
