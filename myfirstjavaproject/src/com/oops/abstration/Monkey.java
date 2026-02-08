package com.oops.abstration;

public class Monkey implements Animal{

	@Override
	public String sound() {
		
		return "mankendhuku leee";
	}

	@Override
	public void eat() {
		System.out.println("eat bananas");
		
	}

	@Override
	public void walk() {
	System.out.println("monkey can walk");
		
	}

	@Override
	public void sleep() {
		System.out.println("monkey sleep");
		
		
	}
	//Default methods are allowed only in interfaces.
//	@Override
//	public default void run() {
//		System.out.println("monkey can run and jump");
//	}
	@Override
	public void run() {
		System.out.println("monkey can run and jump");
	}
	
	
}
