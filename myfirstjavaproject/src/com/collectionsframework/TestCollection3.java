package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class TestCollection3 {

	public static void main(String[] args) {
		Collection<String> str= new LinkedHashSet();//order preserved
		str.add("Raju");
		str.add("Rani");
		str.add("Rangamma");
		
		System.out.println(str.contains("Raju"));//true
		
		System.out.println(str);
		
		Collection<String> str1=new ArrayList();
		str1.add("Rajesh");
		str1.add("Rani");
		
		System.out.println(str1);
		
		
		System.out.println(str.containsAll(str1));//false
		System.out.println(str.containsAll(str));//true
		
		Collection<Integer> hs = new HashSet<>();//order not preserved
		hs.add(30);
		hs.add(10);
		hs.add(20);

		System.out.println(hs);


	}

}
