package com.stringhandling;
//how to create our own immutable class
public class Employee {
     private final int id;
     private final String name;
     
	public Employee(int id, String name) {
		
		this.id = id;
		this.name = name;//String is already immutable
	}

	public int getId() {
		return id;//primitive,immutable
	}
	public String getName() {
		return name;//String is immutable
	}

}
