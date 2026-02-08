package com.oops.abstration;

public class Cat implements Animal{

	@Override
	public String sound() {
	
		return "cat sound!!!!";
	}

	@Override
	public  void eat() {
		System.out.println("cat eating");
		
		
	}

	@Override
	public void walk() {
	System.out.println("cat walk");
		
	}

	@Override
	public void sleep() {
		System.out.println("cat sleep");
		
	}
	

}
