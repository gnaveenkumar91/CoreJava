package com.languagefundamentalsmethods;
//no returntype no arguments
public class TestDemo1 {
	
	
    //no returntype+ no with argments-->main metod
	public static void main(String[] args) {
		System.out.println("main method");
		staticmethod();
		TestDemo1 t1=new TestDemo1();
		t1.instancemethod();
		

	}
	static void staticmethod() {
		System.out.println("hello static method");
	}
	void instancemethod() {
		System.out.println("hello instance method");
	}

}
