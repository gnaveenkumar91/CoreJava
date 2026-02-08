package com.labpractice;

public class CollegeAdmission {
	String name;
	int age;

	CollegeAdmission() {
		name = "naveen";
		age = 21;
	}

	void display() {
		System.out.println("diplay");
		System.out.println(name);
		System.out.println(age);
	}

	public static void main(String[] args) {
		System.out.println("main method");
		CollegeAdmission c1 = new CollegeAdmission();
		c1.display();

	}

}
