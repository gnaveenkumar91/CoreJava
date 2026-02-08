package com.stringhandling;
//wrapper classes are immutable 
public class WrapperObject {

	public static void main(String[] args) {
		Integer a=10;
		Integer b=a;
		a=20;//create a new obj
		System.out.println(b);//still 10
		

	}

}
