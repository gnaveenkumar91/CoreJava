package com.constractors;
//constuctor chaining using this()

public class Animal {
	String color;
	String breed;
	int age;
	String name;

	Animal() {
		//this("harrier");//callin 1 arg
		this(4,"mahi");//calling two arg
		System.out.println("no arg constructor");
		System.out.println("no arg constructor");
		System.out.println("no arg constructor");

	}

	Animal(String breed) {
	
		this(3,"chintu");
		System.out.println("one arg constructor");
		this.breed = breed;
	}
	Animal(int age,String name){
		//this();Recursive constructor invocation Animal()
		System.out.println("two arg constructor");
		this.age=age;
		this.name=name;
				
	}

	public static void main(String[] args) {
		System.out.println("main method ");
		Animal a = new Animal();
		a.display();
//		Animal a2 = new Animal("x");
//		a2.display();
//		Animal a3=new Animal(4,"puppy");
//		a3.display();
//	
		}

	void display() {
		System.out.println("*****************");
		System.out.println("color : " + color);
		System.out.println("breed : " + breed);
		System.out.println("age : " + age);
		System.out.println("name : " + name);
	}

}
