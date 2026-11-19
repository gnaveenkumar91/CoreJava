package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestStudent1 {

	public static void main(String[] args) {
		Student1 s1 = new Student1(56, "raju", 90000.00);
		Student1 s2 = new Student1(32, "kavitha", 98000.00);
		Student1 s3 = new Student1(67, "vijju", 67000.00);
		Student1 s4 = new Student1(18, "ram", 89000.00);

		List<Student1> st = new ArrayList<Student1>();
		st.add(s1);
		st.add(s2);
		st.add(s3);
		st.add(s4);
		
		Collections.sort(st);
		
		for (Student1 s : st) {
			System.out.println(s);
		}
		
	}

}
