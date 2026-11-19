package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo8 {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
		//l.add(1,10);
	   // System.out.println(l);//indexOutOfBoundsException
		
//		l.add(0,10);
//		System.out.println(l);
//		
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(10);
		l.add(0,50);
		l.add(1,60);
		l.add(6,70);
		l.add(90);
		
		l.remove(l.indexOf(10));
		System.out.println(l);

	}

}
