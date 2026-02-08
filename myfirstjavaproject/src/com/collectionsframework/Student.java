package com.collectionsframework;

public class Student {
	
	int sno;
	String name;
	int age;
	long phone;
	double marksP;
	
	@Override
	public String toString() {
		return "Student"
				+ " [sno=" + sno + 
				", name=" + name + 
				", age=" + age + 
				", phone=" +phone + 
				", marksP=" + marksP
				+ "]";
	}

	public Student(int sno, String name, int age, long phone, double marksP) {
		
		this.sno = sno;
		this.name = name;
		this.age = age;
		this.phone = phone;
		this.marksP = marksP;
	}
	

}
