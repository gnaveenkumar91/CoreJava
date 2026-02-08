package com.operators;
//comparision operators == != < <= > >=  ---->boolean expression
//== operator works for primitive datatypes to check the values
//== operators works for object datatypes to check addreess of the object
//if we want to compare string,we must need to use .equals() method\
//Note: .equals() method is always check for the content comparision 
//where as ==methods always check for the addreess comparision
public class TestOpDemo3 {

	public static void main(String[] args) {
		// string literals
		String s1="naveen";
		String s2="naveen";
		String s4="naveen";
		//string object
		String s3=new String("naveen");
		String s5=new String("naveen");
		System.out.println(s1==s2);//true
		System.out.println(s1==s3);//false
		System.out.println(s2==s4);
		System.out.println(s3==s5);//false
		
		
		
		
		System.out.println("*******char**********");
		char c1='A';
		char c2='A';
		System.out.println(c1==c2);
		
		boolean b1=true;
		boolean b2=true;
		System.out.println(b1==b2);
		
		System.out.println("**************");
		int a=100;
		int x=200;
		int b=100;
		
		System.out.println(a==x);//false
		System.out.println(a!=x);//true
		System.out.println(a<x);//true
		System.out.println(a<=x);//true
		System.out.println(a<=b);//true
		System.out.println(a>x);//false
		System.out.println(a>=x);//false
		System.out.println(a>=b);//tue
		
	   

	}

}
