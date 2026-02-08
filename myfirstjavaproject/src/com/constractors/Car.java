package com.constractors;
//no arg contructor
public class Car {
	String Carname;
	String brand;
	String colour;
	double prize;
	 Car(){
		 
		System.out.println(" no arg constructor");
	}

	public static void main(String[] args) {
		System.out.println("main metho strted!!!!");
		 // compiler-generated the object by default constructor automatically
		//ex:  Car c1=new Car(); 
		//here we create user defined default constractor by using Car()
        Car c1=new Car(); 
        
        
        System.out.println(c1.Carname);
        System.out.println(c1.brand);
        System.out.println(c1.colour);
        System.out.println(c1.prize);
	}
	

}
