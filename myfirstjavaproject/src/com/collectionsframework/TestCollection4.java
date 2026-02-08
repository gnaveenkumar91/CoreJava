package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollection4 {

	public static void main(String[] args) {
		Collection<Integer> c=new ArrayList();
		c.add(10);
		System.out.println(c.hashCode());//41 //hashcode(default 1)*31+value
		c.add(10);
		System.out.println(c.hashCode());//1281
		
		
		Collection<Integer> c1=new ArrayList();
		c1.isEmpty();
		System.out.println(c1.isEmpty());//true
		c1.add(100);
		System.out.println(c1.isEmpty());//false
		

	}

}
