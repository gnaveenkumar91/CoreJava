package com.stringhandling;

public class TestStrDemo2 {

	public static void main(String[] args) {
		String s="virat";//1
		String s1="virat";//0
		System.out.println(s==s1);//true
		
		String s2=new String("virat");//1
		System.out.println(s==s2);//false
		
		String s3=new String("Rohit");//2
		String s4="Rohit";//0
		System.out.println(s3==s4);//false

	}

}
