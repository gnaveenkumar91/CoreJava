package com.oops.abstration;

public class Dog implements Animal {

	@Override
	public String sound() {

		return "Dog Sound";
	}

	@Override
	public void eat() {
		System.out.println("dog can eat meat");

	}

	@Override
	public void walk() {
		System.out.println("Dog can walk");

	}

	@Override
	public void sleep() {
		System.out.println("dog sleep");
		
	}

}
