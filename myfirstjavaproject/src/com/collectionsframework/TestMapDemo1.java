package com.collectionsframework;

import java.util.HashMap;
import java.util.Map;

public class TestMapDemo1 {

	public static void main(String[] args) {
		Map<Integer,String>names=new HashMap<>();
		
		names.put(7,"Dhoni");
		names.put(18,"Virat");
		names.put(45, "rohit");
		names.put(1, "rahul");
		names.put(8, "jadeja");
		names.put(33, "Hardhik");
		names.put(34, "pandya");
		names.put(10, "sachin");
		names.put(7, "naveen");
		names.put(null, "java");
		names.put(null, "j2ee");
		names.put(5, null);
		names.put(6, null);
		System.out.println(names.put(44, "Abhishek"));//null-->old value associated with key-->if no old values returns null-->Output → null--->maps added new ->44=Abhishek
		System.out.println(names.put(1, "ravi"));//rahul
		System.out.println(names);
		
	} 

}
