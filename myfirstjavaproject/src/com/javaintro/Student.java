package com.javaintro;

public class Student {
	int sid;
	String sname;
	
	static int instId=666;
	static String instName="vcube";
	//static block
	static {
		System.out.println("static block called");
	}
	//static method
	public static void welcome() {
		System.out.println("welcome : " + Thread.currentThread().getName());
		System.out.println("welcome to vcube");
		System.out.println("welcome to vcube");
		System.out.println("welcome to vcube");
	}
	//instance method
	void hello() {
		System.out.println("hello : " + Thread.currentThread().getName());
		System.out.println("hello vcube students");
		System.out.println("hello vcube students");
		System.out.println("hello vcube students");
		
	}
		
	
//mainblock
	public static void main(String[] args) {
		System.out.println("main method called!");
		System.out.println("main : " + Thread.currentThread().getName());
		System.out.println("vcube student info");
		
		Student s1=new Student();
		welcome();
		s1.hello();
		System.out.println(instId);
		System.out.println(instName);
		System.out.println(s1.sid);
		System.out.println(s1.sname);
		System.out.println("main method ended");
	

	}
//	//static method
//	public static void welcome() {
//		System.out.println("welcome to vcube");
	

}
