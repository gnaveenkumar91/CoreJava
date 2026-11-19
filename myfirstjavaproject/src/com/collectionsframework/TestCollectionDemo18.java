package com.collectionsframework;

import java.util.LinkedHashSet;
import java.util.Set;
//LinkedHashSet
public class TestCollectionDemo18 {

	public static void main(String[] args) {
		System.out.println("************************");
		//Set<Integer>s1=new HashSet<>();
		Set<Integer>s1=new LinkedHashSet<>();
	    s1.add(10);//
	    s1.add(16);//
	    s1.add(18);//
	    s1.add(8);//
	    s1.add(5);//
	    s1.add(33);//
	    s1.add(36);//
	    s1.add(40);//
	    s1.add(null);
	    System.out.println(s1.add(null));//false
	    s1.add(null);
	    System.out.println(s1);
		

	}

}
