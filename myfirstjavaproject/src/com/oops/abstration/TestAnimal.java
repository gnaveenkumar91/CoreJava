package com.oops.abstration;

public class TestAnimal {
	public static void main(String args[]) {
		System.out.println("main method started");
//      Cannot instantiate the type Animal 
//      bcz we cannot create obj to the interface
//     Animal a =new Animal();
		System.out.println("-------cat related info-------");
		Animal c = new Cat(); // we can create obj to child &stores the in interface reference //upcasting
								// abstaction & dynamic dispatching
		// Cat c = new Cat();
		c.eat();// hiding the implentation
		System.out.println(c.sound());
		c.walk();
		c.sleep();
		c.run();
//		This static method of interface Animal can only be accessed as Animal.breath
//		c.breath();
		//we can call static methods with interface name only
		Animal.breath();
		
		System.out.println("-----Dog info------");
//      create an obj of child and storing it into a parent interface reference is the abstarction
//      we can point to interface functionalites but get child behaviours in our implementation
		Animal d = new Dog();
		d.eat();
		d.walk();
		d.sleep();
		d.run();
		
		System.out.println(d.sound());
		Animal.breath();
		System.out.println("------monkey info-----");
		Animal m=new Monkey();
		m.eat();
		m.walk();
		System.out.println(m.sound());
		m.sleep();
		m.run();
		Animal.breath();
		System.out.println(Animal.orgName);

	}
}
