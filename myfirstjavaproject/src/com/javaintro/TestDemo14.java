package com.javaintro;//java 25 features

public class TestDemo14 {
	// without creating object we can access the  instance data directly
	{
		System.out.println("instance block 1");
	}

	void method1() {
		System.out.println(" instance method 1");
	}

	void main() {
		System.out.println("main method atarted");
		method1();
		addition();
		sub();

	}

	void addition() {
		// jvm will not provide default values for local variable
		int a = 10;
		int b = 20;
		System.out.println(a + b);

	}

	static {
		System.out.println("static block 1");

	}
	 static void sub() {
		int x=0;
		System.out.println(x);
	}
}
