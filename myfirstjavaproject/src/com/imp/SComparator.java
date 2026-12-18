package com.imp;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SComparator {

	int id;
	String name;

	public SComparator(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
 
	@Override
	public String toString() {
		return "SComparator [id=" + id + ", name=" + name + "]";
	}

}

class Test1 {
	public static void main(String[] args) {
		SComparator s1 = new SComparator(3, "Naveen");
		SComparator s2 = new SComparator(1, "Rahul");
		SComparator s3 = new SComparator(2, "Kiran");
		List<SComparator> t = Arrays.asList(s1, s2, s3);

		// Comparator<SComparator> st=new Comparator<SComparator>() {

		// @Override
		// public int compare(SComparator o1, SComparator o2) {
		// if(o1.id<o2.id) {
		// return -1;
		// }else if(o1.id>o2.id) {
		// return 1;
		// }else {
		// return 0;
		// }
		// return o1.name.compareTo(o2.name);

		// }
		// };

		Comparator<SComparator> st = (o1, o2) -> o1.id - o2.id;
		Collections.sort(t, st);
		for (SComparator s : t) {
			System.out.println(s);
		}
		System.out.println("completed");
	}
}
