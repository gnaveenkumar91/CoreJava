package com.constractors;
//constructor chaining by using super()method

public class Vehicle1 {
	Vehicle1(){
		System.out.println("no arg constructor from vehicle1");
	}

	public static void main(String[] args) {
		System.out.println("main methodn from vehicle1");

	}

}
class Scooty extends Vehicle1{
	Scooty(){
		//super() by default
		System.out.println("no arg constructor from scooty");
	}
	public static void main(String[] args) {
		System.out.println("main method frmo scooty");
		Scooty s1=new Scooty();
		

	}
}
