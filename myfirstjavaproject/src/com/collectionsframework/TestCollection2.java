package com.collectionsframework;

import java.util.Collection;
import java.util.Vector;
import java.util.ArrayList;


public class TestCollection2 {

	public static void main(String[] args) {
		Collection<Integer> c=new Vector<Integer>();
		c.add(100);
		c.add(200);
		c.add(300);
		c.add(400);
		//c.clear();
		
		System.out.println(c.remove(900));
		//System.out.println(c.removeAll(c));//remove matching elements from collection1 and 2
	
		System.out.println(c);
		
		
		Collection<String> str=new ArrayList<String>();
		str.add("Kavitha");
		str.add("kalyani");
		str.add("kaveri");
		System.out.println(str);
		
		
		Collection col=new ArrayList();
		col.addAll(c);
		col.addAll(str);
		
		System.out.println(col);

	}

}
