package com.oops;
class Vehicle{
	String type;
	Scooty s;//reference type
	
	public Vehicle(String type, Scooty s) {	
		this.type = type;
		this.s = s;
	}
	//copy 
	public Vehicle(Vehicle father) {
		this.type=father.type;
		this.s=new Scooty(father.s.color);
	}
	void show() {
		System.out.println("vehicle type : " +type);
		System.out.println("vehicle color : " +s.color);
	}
	
}
class Scooty{
	String color;

	public Scooty(String color) {
		this.color = color;
	}
	
}
public class Deepcopy1 {

	public static void main(String[] args) {
		Scooty sc=new Scooty("white");
		Vehicle father=new Vehicle("scooty",sc);
		System.out.println("father");
		father.show();
		System.out.println();
		
		Vehicle son=new Vehicle(father);
		son.s.color="black";
		System.out.println("son");
		son.show();
		System.out.println();
		
		System.out.println("father");
	    father.show();
	    System.out.println();
	    

	}

}
