package com.constractors;
//constructor chaining by using super()method
//parent class or super or base
public class Vehicle {
	String name;
	double price;
	
	 Vehicle(){
		this("abc",500000);//two parametirized constructor calling
		 System.out.println("no arg constructor from vehicle");
	 }
	 Vehicle(String name,double price){
		 //super();
		 System.out.println("two parametirized constructor from vehicle");
		 this.name=name;
		 this.price=price;
		 
	 }

	public static void main(String[] args) {
		System.out.println("main method started from Vehicle!!!!!");
	}

}
//child or sub or derived
//whenever we working with the extends keyword by default child class constructor call the super class constructors directly with the help of super()
class Bike extends Vehicle {
	Bike(){
		//hidden super() by default which we cant see but we can return or call super() for readable purpose
		this("chadvukondi firstuu",600000);
		System.out.println("no arg constructors from bike");
	}
	Bike(String name,double price){
		System.out.println("two arg");
		this.name=name;
		this.price=price;
		
	}
	public static void main(String[] args) {
		System.out.println("main method started from Bike!!!!!");
		Bike b =new Bike();
		System.out.println(b.name);
		System.out.println(b.price);
	}
}