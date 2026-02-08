package com.stringhandling;
//concat operator vs concat method
public class TestStrDemo10 {

	public static void main(String[] args) {
		System.out.println("main method started");

		String str = "Naveen";
		String str1 = "java";
		int i1 = 9121;

		System.out.println(str + str1 + i1+false);
		System.out.println(str.concat(str1).concat("hello"));

	}

}
