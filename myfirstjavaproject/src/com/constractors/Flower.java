package com.constractors;
//super
public class Flower {
	 String name="lotus";

	public static void main(String[] args) {
		System.out.println("main method from flower");
		

	}
}
class Rose extends Flower{
	static String name="rose";//overriding the field.if it is not available data in child class then parent class data will come

	public static void main(String[] args) {
		
		System.out.println("main method from Rose");
		Rose r=new Rose();
		r.show();
		//System.out.println(super.name);//CE:can not use super in static context

	}
	void show() {
		System.out.println(super.name);//prints the parent class data by using super
	}
}


