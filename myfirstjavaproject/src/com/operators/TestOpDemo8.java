package com.operators;//interview
//logical opearators && || !---->boolean expression
//logical && work for  boolean expression not for numbers

//bitwise operators & | ^
public class TestOpDemo8 {

	public static void main(String[] args) {
		System.out.println("main method started!!!!!");
		int x=100;
		int y=2000;
		int z=500;
		System.out.println("******* logical not ! ******");
		System.out.println(!(x>y));//true
		System.out.println("*************");
		System.out.println("******logical or*****");
		System.out.println(true || true);//true
		System.out.println(true || false);//true
		System.out.println(false || true);//true
		System.out.println(false || false);//false
		System.out.println("****** || ******");
		System.out.println(x<y || y>z);//true
		System.out.println(x<y || y<z);
		System.out.println(x>y || y>z);
		System.out.println(x>y || y<z);//false
		
		System.out.println("*******logical and *********");
		System.out.println(true && true);
		System.out.println(true && false && true);
		System.out.println(false && true);
		System.out.println(false && false);
		System.out.println("----------&&-------------");
		System.out.println(100<200 && 100 < 500 && 2000 > 500);
		System.out.println(x<y && x <z && y>z);
		System.out.println(x>y && x<z && y>z);//false
		System.out.println(x>y && x>z);//false
		System.out.println(x<y && y<z);//false
		

	}

}
