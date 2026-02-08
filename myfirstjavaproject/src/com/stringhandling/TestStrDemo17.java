package com.stringhandling;

public class TestStrDemo17 {

	public static void main(String[] args) {
	 String s1="naveen";
	 char[] ch= new char[127];
	 s1.getChars(0, 3,ch,0);
	 System.out.println(ch);

	}

}
