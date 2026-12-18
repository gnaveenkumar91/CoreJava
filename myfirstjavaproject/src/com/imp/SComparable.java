package com.imp;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class SComparable implements Comparable<SComparable> {

	public SComparable(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	int id;
	String name;

	@Override
	public String toString() {
		return "SComparable [id=" + id + ", name=" + name + "]";
	}

	public int compareTo(SComparable o) {
//		if (this.id < o.id) {
//			return -1;
//		} else if (this.id > o.id) {
//			return 1;
//		} else {
//			return 0;
//		}
		
         return this.name.compareTo(o.name);
	}

}
class Test{
	public static void main(String args[]) {
		  SComparable s1 = new SComparable(3, "Naveen");
	        SComparable s2 = new SComparable(1, "Rahul");
	        SComparable s3 = new SComparable(2, "Kiran");
		List<SComparable> t=Arrays.asList(s1,s2,s3);
		
		Collections.sort(t);
		
		for(SComparable s:t) {
			System.out.println(s);
		}
	}
}
