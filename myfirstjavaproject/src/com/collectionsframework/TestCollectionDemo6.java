package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

//List
public class TestCollectionDemo6 {

	public static void main(String[] args) {
	 System.out.println("main method started");
	//  ArrayList<Integer> l=new ArrayList<>();//we cant show the direct to the end users
       List<Integer> l=new ArrayList<>();
       l.add(10);
       l.add(10);
       l.add(10);
       l.add(7);
       l.add(45);
       l.add(1,8);
       
       l.set(2, null);
       
       System.out.println(l.get(5));
       
       l.add(10);
       l.add(null);
       l.add(null);
       l.add(null);
       
       System.out.println(l);
	}

}
