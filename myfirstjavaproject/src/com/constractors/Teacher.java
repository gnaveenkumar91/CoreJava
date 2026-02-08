package com.constractors;
//child class
class Srikanth extends Teacher{
	Srikanth(){
		super("java","naveen",21,100000,32);
		System.out.println("no arg constructor from srikanth");
	}
	
	public static void main(String[] args) {
		System.out.println("main method from srikanth");
		Srikanth s1=new Srikanth();
		System.out.println(s1.name);
		System.out.println(s1.subject);
		System.out.println(s1.sal);
		System.out.println(s1.age);

	}
}
//parent class
public class Teacher {
	String subject;
	String name;
	int phone;
	double sal;
	int age;
	Teacher(){
		System.out.println("no arg constructor from teacher");
	}
	

	public Teacher(String subject, String name, int phone, double sal, int age) {
		super();
		System.out.println("parameterized constructor from teacher");
		this.subject = subject;
		this.name = name;
		this.phone = phone;
		this.sal = sal;
		this.age = age;
	}


	public static void main(String[] args) {
		System.out.println("main method from teaaacher");

	}

}
