package com.oops.abstration;

public interface Animal {
	public static void main(String args[]) {
		System.out.println("main method started");
	}

//all variablews ARE by default public static final
	public static final String orgName = "Animal park";

//all abstarct methods are by default public abstarct 
//which provides only declaration
	public abstract String sound();

	public abstract void eat();

	public abstract void walk();

	void sleep();

//backward compatibility--->old code should still work even after new changes are made in the interface-->default methods
//default methods can override!

	default void run() {
		System.out.println("every animal can run");
		hello();
	}

	default void run1() {
		System.out.println("all animal can run and run1 called");
		hello();
	}

//we cannot override-->provide constant behaviour for all the methods
	//we can call static methods with interface name only
	static void breath() {
		System.out.println("manakendhuku leeee");
	}

	// private methods : to avoid duplicate code from defaut methods
	private void hello() {
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
	}

}
