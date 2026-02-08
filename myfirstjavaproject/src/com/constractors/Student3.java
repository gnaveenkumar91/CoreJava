package com.constractors;
//constructor overloading

public class Student3 {
	int sid;
	String sname;
	long phone;
	int age;
	String city;
	Student3(int sid,String sname){
		System.out.println("2 arg parameterized constructor");
		this.sid=sid;
		this.sname=sname;
		
	}
	
	Student3(long phone,int age,String city){
		System.out.println("3 arg parameterized constructor");
    this.phone=phone;
	this.age=age;
	this.city=city;
	}
	Student3(){
		System.out.println("no arg constructor");
		
	}

	public static void main(String[] args) {
		System.out.println("main method started!");
		Student3 s1=new Student3(1,"januu");
		s1.disply();
		Student3 s2=new Student3();
		s2.disply();
		Student3 s3=new Student3(234560000986L,67,"hyd");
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
