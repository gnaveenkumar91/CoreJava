package com.stringhandling;

public class TestStrDemo7 {

	public static void main(String[] args) {
	System.out.println("main method started");
	
	String s1="java";//SCP->1 object
	String s2="java";//0
	String s3="java";//0
	
	 s3="naveen";
	 
	 System.out.println(s1);//java
	 System.out.println(s2);//java
	 System.out.println(s3);//naveen
	 
	 String s4=new String("Vcube");//2 object
	 String s5=new String("Vcube");//1
	 String s6=new String("Vcube");//1
	 String s7=new String();
	 s7=s6;
	 System.out.println(s7);
	
	System.out.println("main method ended");

	}

}
