package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestStudent2 {

	public static void main(String[] args) {
		Student2 s1= new Student2(90,"ureka");
		Student2 s2= new Student2(56,"sahashi");
		Student2 s3= new Student2(89,"subbu");
		
		List<Student2> st= new ArrayList<>();
		st.add(s1);
		st.add(s2);
		st.add(s3);
	
		Comparator<Student2> c= new Comparator<Student2>() {
			
			

			@Override
			public int compare(Student2 o1, Student2 o2) {
//				if(o1.id<o2.id) {
//					return -1;
//				}else if(o1.id>o2.id) {
//					return 1;
//				}
//				else {
//					return 0;
//				}
				return o1.name.compareTo(o2.name);
			}
		};
		
		Collections.sort(st,c);///
		
		for(Student2 s:st) {
			System.out.println(s);
		}
		
	}

}
