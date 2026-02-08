package com.constractors;
//public,private,default modifiers for constructors
class Bye { //default constructor scope is class scope that is default
	
}

public class TestStudent1 {

	public static void main(String[] args) {
		System.out.println("main method started");
	  Student s1=new Student();//we can create the object one class to another class
	  System.out.println(s1.age);
	  
	  
	  Bye h=new Bye();
	  
	}
	
	

}
