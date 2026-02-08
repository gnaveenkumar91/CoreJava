package com.javaintro;

public class TestDemo6 {

	public static void main(String[] args) {
	System.out.println("main method started");
    method1();
	}
	//in static,we cant call instance methods directly,we must need to create objects
	static void method1() {
		System.out.println("method1 called");
		TestDemo6 t=new TestDemo6();
		t.method2();
	}
	//yes,we can call instance methods in instance method directly
	void method2(){
		System.out.println("method2 called");
		method3();
	}
	void method3(){
		System.out.println("method3 called");
		method4();
	}
	static void method4() {
		System.out.println("method4 called");
		TestDemo6 c=new TestDemo6();
		
		c.method5();
	}
	void method5() {
		System.out.println("method5 called");
	}
	

}
