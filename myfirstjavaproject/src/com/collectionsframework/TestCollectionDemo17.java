package com.collectionsframework;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
//HashSet and HashMap
public class TestCollectionDemo17 {

	public static void main(String[] args) {
		Map<Integer,String> h=new HashMap<>();
		h.put(7, "Dhoni");//7
		h.put(18, "Kohli");//2
		h.put(45, "Rohit");//13
		h.put(1, "Rahul");//1
		h.put(33, "Harhik");//1
		h.put(7, "Srikanth");//7
		System.out.println(h);
		
		System.out.println("-----------------------");
		
		//Constructs a new, empty set; the backing HashMap instance has default initial capacity (16) and load factor (0.75).
		Set<Integer>s=new HashSet<>();
	   //public boolean add(E e) {
       //return map.put(e, PRESENT)==null;
       // }
	   // Dummy value to associate with an Object in the backing Map
	   // static final Object PRESENT = new Object();
	    s.add(10);//---10/16--10
	    s.add(16);//0
	    s.add(18);//2
	    s.add(8);//8
	    s.add(5);//5
	    s.add(33);//1
	    s.add(36);//4
	    s.add(40);//8
	    s.add(50);//2
	    s.add(60);
	    s.add(4);
	    s.add(7);
	    s.add(11);
	    s.add(null);//
	    s.add(null);//
	    s.add(null);//
	    System.out.println(s);
	    
	    System.out.println("************************");
		Set<Integer>s1=new HashSet<>(32);
	    s1.add(10);//---10/32--10
	    s1.add(16);//
	    s1.add(18);//
	    s1.add(8);//
	    s1.add(5);//
	    s1.add(33);//
	    s1.add(36);//
	    s1.add(40);//
	
	    s1.add(null);//
	    s1.add(null);//
	    System.out.println(s1.add(null));//false
	    System.out.println(s1);
	    

	}

}
