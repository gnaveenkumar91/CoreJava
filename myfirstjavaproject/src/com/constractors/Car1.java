 package com.constractors;

public class Car1 {
	String model;
	String brand;
	String color;
	double price;
	//no arg constructor
//	 Car1(){
//		 
//		System.out.println("no arg constructor");
//		model="unknow";
//		brand="unknow";
//		color="unknow";
//		
//	}
	Car1(String model,String brand,String color,double price){
		
		System.out.println("parametirized constuctor");
		this.model=model;
		this.brand=brand;
		this.color=color;
		this.price=price;
	}
	 

	public static void main(String[] args) {
		System.out.println("main method strted!!!!");

		//the below object is created with the help of default constructor
		//ex:  Car c1=new Car();
		//the below object is created with the help of no-arg constructor
//        Car1 c2=new Car1();
//        c2.show();
        Car1 c3=new Car1("sonet","kia","red",30000.000);
        c3.show();
        Car1 c4=new Car1("anite","rai","green",40000);
        c4.show();
        Car1 c2=new Car1();
        c2.show();
       
	}
	 Car1(){
		 
			System.out.println("no arg constructor");
			model="unknow";
			brand="unknow";
			color="unknow";
			
		}
	
	

	void show() {
		System.out.println("******************");
		System.out.println("model of the car : "+ model);
	    System.out.println("brand of the car : " + brand);
	    System.out.println("color of the car : " + color);
	    System.out.println("price of the car : " + price);
	    
	}
}
