package com.constractors;
//no arg and parameterized 
public class Student {//we cant give the private to the classes C.E
	String name;
	int age;
	String  course;
	 //private
	Student(){//but we can the private to the constructors.which is used to not created the objects in another class
		System.out.println("no arg constructor");
		name="unknow";
		age=21;
		
		
	}
     //default modifier..>access the with in package
	 Student(String name,int age,String course)
	//Student(String a,int b,String c)
	//here we acces the data by using a,b,c variables but it is not readable and flexible
	//thats why we are using name age course
	//this keyword is used to invoke current class object data members
	{
		System.out.println("paremeterized constractor");
		this.name=name;
		this.age=age;
		this.course=course;
//		name=a;
//		age=b;
//		course=c;
		
	}


	public static void main(String[] args) {
		System.out.println("main method started!!!!");
		System.out.println("************************");
		Student s1=new Student();
		s1.display();
		 System.out.println("*************************");
		Student s2=new Student("padma",26,"cse");
		s2.display();
		Student s3=new Student("mallesh",22,"ece");
		s3.display();
		

	}
	void display() {
		System.out.println("display method!!!");
		System.out.println("student name : " +name);
		System.out.println("student age : " +age);
		System.out.println("course of the student " +course);
	}

}
