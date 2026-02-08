package com.stringhandling;
//immutable
public class TestStrDemo4 {

	public static void main(String[] args) {
		String s1="rohit";
		String s2="sharma";
		s1.concat(s2);
		System.out.println(s1);//rohit
		System.out.println(s2);//sharma
		
		String s3="srikanth";
		String s4="java";
		s3=s3.concat(s4);
		System.out.println(s3);//srikanthjava

		
		String str1="sachin";
		String str2="Tendulkar";
		System.out.println(str1.concat(str2));//sachinTendulkar
	}

}
