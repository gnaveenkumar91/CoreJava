package com.oops.abstration;

public abstract class Employee {
	String name;
	int id;
	Employee(String name, int id) {
     this.name=name;
     this.id=id;
	}

	abstract void calculateSalary();

	void display() {
		System.out.println("name " +name);
		System.out.println("name " +id);

	}

}

class FullTimeEmployee extends Employee {
int  mothlysal;

	FullTimeEmployee(String name, int id,int monthlysal) {

		super(name, id);
		this.mothlysal=monthlysal;

	}

	@Override
	void calculateSalary() {
		int sal=mothlysal;
		System.out.println("full time sal "+ sal);
		

	}
}

class PartTimeEmployee extends Employee {
	int hours;
	int hoursrate;

		PartTimeEmployee(String name, int id,int hours,int hoursrate) {
			super(name, id);
			this.hours=hours;
			this.hoursrate=hoursrate;

		}

		@Override
		void calculateSalary() {
			int sal=hours*hoursrate;
			System.out.println("parttime sal"+ sal);
			
		}

	
}