package com.javaintro;

public class TestDemo12 {
//	TestDemo12 t1= new TestDemo12();
	static {
		System.out.println("static block2 called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");

	}
	//Exception in thread "main" java.lang.StackOverflowError
	//because object created static and instance blocks then stack overflows 
	static {		
		TestDemo12 t1= new TestDemo12();

		System.out.println("static block1 called");
	}
	{
		TestDemo12 t2= new TestDemo12();
		System.out.println("instance block called");
		
	}

}
