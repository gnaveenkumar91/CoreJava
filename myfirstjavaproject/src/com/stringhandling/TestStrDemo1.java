package com.stringhandling;
//how to create String Objects in java?
//there are 4 ways 
public class TestStrDemo1 {

	public static void main(String[] args) {
		//string literals are storing into SCP
		String str="naveen";//it creates only one object
		String str1="naveen";//it will not create new object,its pointing to the old object with same reference
	
		System.out.println(str==str1);//TRUE
		
		String str2=new String("java");//it creates two objects one is in heap with reference+another one is scp without reference
		
		//it creates only one in heap memory,because already we have the below object in scp
		String str3=new String("java");
		
		System.out.println(str2==str3);//FALSE

	}

}
