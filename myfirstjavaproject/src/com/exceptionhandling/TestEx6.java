package com.exceptionhandling;
//NullPointerException
public class TestEx6 {

	public static void main(String[] args) {
		System.out.println("main memthod started");
		String name="srikanth";
		System.out.println(name.length());
		
		String name1="null";
		System.out.println(name1.length());
		try {
		String name2=null;
		System.out.println(name2.length());//null dot(.) any operation is NPE
		}
		catch(NullPointerException n) {
			System.err.println("in catch");
			System.err.println(n.toString());
		}
//		catch(ArithmeticException n) {
//			System.out.println("in catch");
//			System.out.println(n.getMessage());
//		}
		
		System.out.println("main method ended");
		System.out.println("main method ended");
		System.out.println("main method ended");
		System.out.println("main method ended");
		System.out.println("main method ended");
		

	}

}
