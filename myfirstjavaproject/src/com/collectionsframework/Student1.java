package com.collectionsframework;

//comparable
public class Student1 implements Comparable<Student1> {
	int id;
	String name;
	double salary;

	public Student1(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Student1 [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}

	@Override
	public int compareTo(Student1 o) {
//
//		if (this.salary < o.salary) {
//			return -1;
//		} else if (this.salary > o.salary) {
//			return 1;
//		} else {
//			return 0;
//		}
		return this.name.compareTo(o.name);
	}

}
