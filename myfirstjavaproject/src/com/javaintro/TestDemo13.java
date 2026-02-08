package com.javaintro;

public class TestDemo13 {
	static TestDemo13 t2= new TestDemo13();
	static int a=10;
	static {
		System.out.println(a);
		System.out.println("static 1 called");
	}
	//static TestDemo13 t1= new TestDemo13();
	{   System.out.println(a);
		System.out.println("instanec 1 called");
	}

	public static void main(String[] args) {
		System.out.println("main method");
		System.out.println(a);
		

	}
	static {
		System.out.println("static 2called");
	}

}
