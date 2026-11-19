package com.collectionsframework;
//comparator--> without changing the original class
public class Student2 {
	int id;
	String name;

	@Override
	public String toString() {
		return "Student2 [id=" + id + ", name=" + name + "]";
	}

	public Student2(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

}
