package com.oops;

class Student implements Cloneable {
	String sname;
	Address address;

	public Student(String sname, Address address) {
		this.sname = sname;
		this.address = address;
	}

	@Override // use for child classes
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}
}

class Address {
	String city;

	public Address(String city) {
		this.city = city;
	}

}

public class ShallowCopy2 {

	public static void main(String[] args) throws CloneNotSupportedException {
		System.out.println("main method started");
		Address add = new Address("hyd");

		System.out.println("before clone !");

		Student s1 = new Student("naveen", add);
		System.out.println(s1.sname);
		System.out.println(s1.address.city);

		System.out.println("after clone !");
		Student s2 = (Student) s1.clone();
		System.out.println(s2.sname);
		System.out.println(s2.address.city);
		s2.address.city = "vijayawada";
		System.out.println("**************************");
		System.out.println(s1.sname);
		System.out.println(s1.address.city);
		System.out.println(s2.sname);
		System.out.println(s2.address.city);

		System.out.println("main emthod ended");

	}

}