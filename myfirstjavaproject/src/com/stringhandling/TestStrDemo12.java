package com.stringhandling;

public class TestStrDemo12 {

	public static void main(String[] args) {
		System.out.println("main method started");
	   String str1="Vcube";
	   String str2="Java";
	   
	   System.out.println(str1.contentEquals("Vcube"));//true
	   System.out.println(str2.contentEquals("java"));//false
	   
	   char[] ch= {'n','a','v','e','e','n'};
	   String str3=new String(ch);
	   String str=String.copyValueOf(ch);
	   String str4=String.valueOf(ch);
	   
	   
	   System.out.println(str4);
	   System.out.println(str);
	   System.out.println(str3);
	
	}
	

}
