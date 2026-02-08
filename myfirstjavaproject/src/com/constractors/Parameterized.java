package com.constractors;

public class Parameterized {
	String name;
	String  brand;
	double sal;
//if we have paramitirized consructor then we want  
//to create object without passing any values in such cases
//***we must need to have no arg constructor
	Parameterized(){
		System.out.println("no arg constructor");
	}
	
	Parameterized(String name,String brand,double sal){
		System.out.println("parameterized constructor");
		this.name=name;
		this.brand=brand;
		this.sal=sal;
	}

	public static void main(String[] args) {
		System.out.println("main method!!!!!!");
		Parameterized p1= new Parameterized();
		p1.show();
		//whenever we dont pass any values in paramitirized constructor
		//then it will consider as no arg constructor
		Parameterized p2=new Parameterized("ramya","xyz",120000);
		p2.show();


	}
	void show() {
		System.out.println("show method called");
		System.out.println("name of the emp : " +name);
		System.out.println("name of the brand : " +brand);
		System.out.println("name of the emp sal : " +sal);
	}

}
