package com.javaintro;

public class TestDemo5 {
//	 static TestDemo5 t1=new  TestDemo5();
	//TestDemo5 t1=new  TestDemo5();
	{
		
   //	 TestDemo5 t=new  TestDemo5();
		System.out.println("instance block1 called");
	}
	{
		System.out.println("instance block2 called");
	}
	static {
//		TestDemo5 t=new  TestDemo5();
		System.out.println("staticblock1 called");
	}
	static {
		System.out.println("staticblock2 called");
	}
//	static TestDemo5 t=new  TestDemo5();
	

	public static void main(String[] args) {
		System.out.println("main method started");
		 TestDemo5 t=new  TestDemo5();
		method1();
		t.method2();

	}
	static void method1() {
		System.out.println("method1 called");
	}
	void method2() {
		System.out.println("method2 called");
	}

}
