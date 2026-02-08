package com.constractors;

public class Student1 {
	int sid;
	String sname;
	long phone;
	int age;
	String city;
	Student1(int sid,String sname){
		System.out.println("2 arg parameterized constructor");
		this.sid=sid;
		this.sname=sname;
		
	}
	
	Student1(long phone,int age,String city){
		System.out.println("3 arg parameterized constructor");
    this.phone=phone;
	this.age=age;
	this.city=city;
	}
	Student1(){
		System.out.println("no arg constructor");
		
	}

	public static void main(String[] args) {
		System.out.println("main method started!");
		Student1 s1=new Student1(1,"januu");
		s1.disply();
		Student1 s2=new Student1();
		s2.disply();
		Student1 s3=new Student1(23456L,67,"hyd");
		s3.disply();
		
		

	}
	void disply() {
		System.out.println("*************");
		System.out.println("student id : " + sid);
		System.out.println("student name : " + sname);
		System.out.println("student phone : " + phone);
		System.out.println("student age : " + age);
		System.out.println("student city : " + city);
		System.out.println("+++++++++++++++++");
	}

}
