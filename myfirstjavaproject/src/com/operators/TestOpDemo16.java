package com.operators;
class Animal{
	String name="monkey";
}
class Dog extends Animal{
	 String name="dog";
}
public class TestOpDemo16 {

	public static void main(String[] args) {
	 Dog d=new Dog();
	 System.out.println(d.name);
	 
	 Animal a= new Animal();
	 System.out.println(a.name);
	 
	 System.out.println(d instanceof Dog);
	 System.out.println(d instanceof Animal);
	 
	 System.out.println(a instanceof Dog);
	 System.out.println(a instanceof Animal);
	 

	}

}
