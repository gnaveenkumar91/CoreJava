package com.javaintro;

public class TestDemo11 {
	//in static,we can call static methods directly
	static void method1() {
		method2();
		System.out.println("static method1 called");
	}
	static void method2() {
		System.out.println("static method2 called");
		method3();
	}
	//in static,if we want to call instance data members,we must need to create object
	static void method3() {
		TestDemo11 t1= new TestDemo11();
		t1.method4();
		System.out.println("static method3 called");
	}
	//in instance method,yes we can call instance methods directly
	void method4() {
		System.out.println("instance method1 called");
		method5();
	}
	void method5() {
		System.out.println("instance method2 called");
		method6();
	}
	void method6() {
		System.out.println("instance method3 called");
		
	}
	//in instance,we can call static directly
	void method7() {
		method1();
		System.out.println("instance method4 called");
		
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		method1();
	}

}
