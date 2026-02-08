//memory management...>stack area 
package com.javaintro;

public class TestDemo4 {
	// static method
	static void welcome() {
		System.out.println("welcome method called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		TestDemo4 c = new TestDemo4();
		// calling the static method
		welcome();
		// calling the instance method
		c.hello();

		System.out.println("main method ended");

	}

	// instance method
	void hello() {
		System.out.println("hello method called");

	}

}
