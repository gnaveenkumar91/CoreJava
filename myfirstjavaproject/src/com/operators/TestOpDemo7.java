package com.operators;

public class TestOpDemo7 {

	public static void main(String[] args) {
		System.out.println("main method started!!!");
		
		int a=5;
		int b=6; 
		System.out.println(a++ + b-- + ++b +a++);//23
		
		System.out.println(++a + b++ + --b +a-- + a + b);//41
		System.out.println("a value : "+a);
		System.out.println("b value : "+b);


	}

}
