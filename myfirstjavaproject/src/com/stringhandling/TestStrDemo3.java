package com.stringhandling;

public class TestStrDemo3 {

	public static void main(String[] args) {
		String s1="virat";
		String s2="kohli";
		//runtime concatination
		String s3=s1+s2;//s3->new object in heap
		System.out.println(s3);//1
		
		String s4="viratkohli"; //s4->existing object in scp->1
		
		System.out.println(s3==s4);//false
		//re-assigning
		//String s6=new String("java");
		//String s5=s6;
		String s5=s4;
		System.out.println(s5);
		System.out.println(s4==s5);//true

	}

}
