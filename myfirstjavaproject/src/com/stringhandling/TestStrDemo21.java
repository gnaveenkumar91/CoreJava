package com.stringhandling;

public class TestStrDemo21 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		String s1="";
		String s2=" ";
		String s3=null;
		//Returns true if, and only if, length() is 0.
		System.out.println(s1.isEmpty());//true
		//Returns true if the string is empty or contains only white space codepoints, otherwise false.
		System.out.println(s1.isBlank());//true
		
		System.out.println(s2.isEmpty());//false
		System.out.println(s2.isBlank());//true
		
		//System.out.println(s3.isEmpty());//java.lang.NullPointerException:
		//System.out.println(s3.isBlank());//

	}

}
