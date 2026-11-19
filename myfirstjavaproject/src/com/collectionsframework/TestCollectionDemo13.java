package com.collectionsframework;

import java.util.Enumeration;
import java.util.Vector;

//Vector class
public class TestCollectionDemo13 {

	public static void main(String[] args) {

		Vector<Integer> v = new Vector<>();
		v.addElement(10);
		v.addElement(18);
		v.addElement(15);
		v.addElement(12);
		v.addElement(19);
		v.addElement(20);
		v.addElement(22);
		v.addElement(21);
		v.addElement(30);
		v.addElement(40);
		v.addElement(2);
		
		System.out.println(v);
	    System.out.println(v.capacity());
		System.out.println(v.size());
		Enumeration<Integer> en = v.elements();
		while (en.hasMoreElements()) {
			System.out.print(en.nextElement()+" ");
		}

	}

}
