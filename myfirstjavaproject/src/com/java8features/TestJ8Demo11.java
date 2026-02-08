package com.java8features;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

class Student {
	int id;
	double marks;
	String name;

	public Student(int id, double marks, String name) {
		super();
		this.id = id;
		this.marks = marks;
		this.name = name;
	}
}

public class TestJ8Demo11 {

	public static void main(String[] args) {
		
		Predicate<Student>  p1=(st) -> st.marks>25;
		Predicate<Student>  p2=(st) -> st.name.contains("a");
		Predicate<Student>  p3= p1.and(p2);
		
		Function<Student,String> f1=(st) ->{
		String grade="";
		if(st.marks >=90) {
			grade="A";
		}else if(st.marks >=80) {
			grade="B";
		}else if(st.marks >=70) {
			grade="c";
		}else if(st.marks >=60) {
			grade="D";
		}else if(st.marks >=35) {
			grade="just passed";
		}else {
			grade="F";
		}
		return grade;
		};
		
		Consumer<Student> c1=(s) ->{
			System.out.println("Student ID : " + s.id);
			System.out.println("Student Name : " + s.name);
			System.out.println("Student Marks : " + s.marks);
			System.out.println("Grade : " +f1.apply(s));
			System.out.println("*********************");
		};

		Student s1 = new Student(1, 99.9, "naveen");
		Student s2 = new Student(2, 67.8, "ram");
		Student s3 = new Student(3, 35.9, "samba");
		Student s4 = new Student(4, 26.7, "lavanya");

		Student[] listOfStudents = { s1, s2, s3, s4 };
		for (Student s : listOfStudents) {
			if(p3.test(s)) {
				c1.accept(s);
			}

		}

	}

}
