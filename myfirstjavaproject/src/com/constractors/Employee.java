package com.constractors;
// constructor chaining by using this() method
public class Employee {
	int eid;
	String ename;
	double esal;
	long phone;
	int age;
	Employee(){
		this(1,"unknow");//calling two arg constructor
		System.out.println("no arg constructor");
		
	}
	Employee(int eid,String ename){
		this(eid,ename,300000);//calling three arg constructor in 2
		System.out.println("two arg constructor");
		this.eid=eid;
		this.ename=ename;
		
		
	}
	Employee(int eid,String ename,double esal){
		//this();//CE: Recursive constructor invocation Employee()
		System.out.println("three arg constructor");
		this.eid=eid;
		this.ename=ename;
		this.esal=esal;
		
	}
	

	public static void main(String[] args) {
		System.out.println("main method started!");
		Employee emp1=new Employee();
		emp1.show();
		Employee emp2=new Employee(2,"nani");
		emp2.show();
//		Employee emp3=new Employee();
//		emp3.show();
		

	}
	void show() {
		System.out.println("********************");
		System.out.println("emp id : " + eid);
		System.out.println("emp name : " + ename);
		System.out.println("emp sal : " + esal);
		System.out.println("emp phone : " + phone);
		System.out.println("emp name : " + age);
		System.out.println("********************");
	}

}
