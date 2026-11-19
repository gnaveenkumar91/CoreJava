package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo7 {

	public static void main(String[] args) {
		List<String> l1=new ArrayList<>();
		l1.add("j2se");
		l1.add("j2ee");
		l1.add("spring");
		l1.add("spring boot");
		l1.add("microservices");
		
		l1.remove("spring");
		System.out.println(l1.indexOf("j2se"));
		System.out.println(l1.get(l1.indexOf("j2se")));
		System.out.println(l1.get(3));
	//	System.out.println(l1.get(5)); java.lang.IndexOutOfBoundsException
		
		System.out.println(l1);
		
		//Constructs an empty list with an initial capacity of ten.
		List<Integer> l=new ArrayList<>();
	       l.add(10);
	       l.add(10);
	       l.add(10);
	       l.add(7);
	       l.add(1,15);
	       l.add(1,8);
	       
	       
	     //  l.add(9,35);//java.lang.IndexOutOfBoundsException:
	      l.remove(1);
	      l.remove(l.indexOf(10));
	       
          System.out.println(l);
	}

}
