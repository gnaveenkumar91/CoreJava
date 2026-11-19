package com.exceptionhandling;

public class TestEx4 {

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println(0.0/0);//NaN
		try {
			System.out.println("in try");
//	        System.out.println(0.0/0.0);//NaN-->Not a number
//			System.out.println(0.0/0);//NaN
		    System.out.println(0/0);//AE
			System.out.println(10.5/0);//Infinity
			//System.out.println(100/0);//AE    
			
		}catch(Exception e) {
			System.err.println("in catch");
			System.err.println(e.toString());
		}
		
		System.out.println("main method ended");

	}

}
