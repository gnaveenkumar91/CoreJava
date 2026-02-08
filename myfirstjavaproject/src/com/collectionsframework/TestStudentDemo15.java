package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class TestStudentDemo15 {

	public static void main(String[] args) {
		Student s1=new Student(18,"virat",38,9999999999999L,97.3);
		Student s2=new Student(13,"ra",38,9999999999999L,97.4);
		Student s3=new Student(11,"suraj",38,9999999999999L,97.5);
		Student s4=new Student(17,"mahi",38,9999999999999L,97.6);
		Student s5=new Student(16,"gnk",38,9999999999999L,97.7);
		
		
		List<Student>listOfStudent=new ArrayList<>();
		listOfStudent.add(s1);
		listOfStudent.add(s2);
		listOfStudent.add(s3);
		listOfStudent.add(s4);
		listOfStudent.add(s5);
		
	for(Student s:listOfStudent) {
		System.out.println(s);
	}

	}

}
