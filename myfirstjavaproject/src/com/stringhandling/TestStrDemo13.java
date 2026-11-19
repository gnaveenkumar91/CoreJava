package com.stringhandling;

public class TestStrDemo13 {

	public static void main(String[] args) {
		System.out.println("main method started");
		String[] names = { "Abhishek", "Tilak", "naveen", "Padmalatha", "Mallesh","Ramesh","Srikanth","kavitha" };
        
		for (String name : names) {
			if (name.toLowerCase().contains("a")) {
                System.out.println(name);
			}
		}
		System.out.println("-----------------------------");
       for(String name:names) {
    	   if((name.startsWith("A")|| name.startsWith("k"))&& (name.endsWith("h") || name.endsWith("a"))) {
    		   System.out.println(name);
    	   }
       }
	}

}
