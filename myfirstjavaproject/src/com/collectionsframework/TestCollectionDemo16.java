package com.collectionsframework;

import java.util.HashSet;
import java.util.Set;

public class TestCollectionDemo16 {

	public static void main(String[] args) {
		Set<Integer> s1 = new HashSet<>();
		s1.add(10);//16)10( --->10
		s1.add(1);
		s1.add(32);
		s1.add(51);
		s1.add(5);
		s1.add(3);
		s1.add(68);// 32 1 51 3 68 5 10
		System.out.println(s1);
		Set<String> s = new HashSet<>();
		s.add("j2se");
		s.add("j2se");
		s.add("j2ee");
		s.add("j2me");
		s.add("j2se");
		s.add("Spring");
		s.add("Spring boot");
		System.out.println(s);

	}

}
