package com.exceptionhandling;

public class TestEx2 {

	public static void main(String[] args) {
		System.out.println("main method started");
		try {
			System.out.println("in try ");
		
			//System.out.println(10/0);
			System.out.println(10.9/0);//***Infinity
			//System.out.println(10/0);
			
		}
		catch(Throwable e) {
			System.err.println("in catch"); 
			System.out.println("print trace method");
			e.printStackTrace();
			//System.out.println(e.printStackTrace());
			System.out.println("to string method");
			System.out.println(e.toString());
			System.out.println("getmessage method");
			System.out.println(e.getMessage());
		}
//		catch(Object e) {                   No exception of type Object can be thrown; 
//			System.err.println("in catch");an exception type must be a subclass of Throwable
//		}
		System.out.println("main method ended");

	}

}
