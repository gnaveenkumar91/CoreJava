package com.pack1;

public class Student {
	int id;
	String name;
	String college;
	String branch;
	Student(){
		this(101);
		System.out.println("no arg");
	}
	Student(int id){
		this("naveen","vbit");
		System.out.println("one arg  "  );
		this.id=id;
	}
	Student(String name,String college){
		this("cse");
		System.out.println("two arg ");

		
		this.name=name;
		this.college=college;
	}
	Student(String branch){
		//this();
		System.out.println("thrre arg");
		this.branch=branch;
	}
	
	
	

	public static void main(String[] args) {
		
		Student s1=new Student();
		s1.show();
		Student s2=new Student();
		s2.show();
		Student s3=new Student();
		s3.show();
		Student s4=new Student();
		s4.show();
		

	}
	void show() {
		System.out.println("******************");
		System.out.println("id : "+ id);
		System.out.println("name : "+ name);
		System.out.println("college : "+ college);
		System.out.println("branch : "+ branch);
		System.out.println("******************");
	}

}

