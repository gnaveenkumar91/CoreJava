package com.javaintro;

public class TestDemo10 {
	{
		System.out.println("instance block1 called");
	}
	{
		System.out.println("instance block2 called");
	}
	{
		System.out.println("instance block3 called");
	}
	{
		System.out.println("instance block4 called");
	}
	static {
		System.out.println("static block1 called");
	}
	static {
		System.out.println("static block2 called");
	}
	static {
		System.out.println("static block3 called");
	}
	static {
		System.out.println("static block4 called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		TestDemo10 t= new TestDemo10();

	}

}
