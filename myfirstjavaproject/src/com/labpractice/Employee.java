package com.labpractice;

public class Employee {
	int id;
    String name;
    Employee(){
    	id=0;
    	name="unknow";
    	System.out.println("no arg constructor");
    }
    Employee(int id,String name){
    	System.out.println("parameterized constructor");
    	this.id=id;
    	this.name=name;
    	
    	
    }
     void display() {
    	System.out.println("display method  ");
    	System.out.println("id of emp  : " + id);
    	System.out.println("name of emp : " + name);
    	System.out.println("--------------------------");
    }
	public static void main(String[] args) {
		System.out.println("main method");
		Employee e=new Employee();
		e.display();
		Employee e1=new Employee(1,"Janu");
		e1.display();
		
		

	}

}
