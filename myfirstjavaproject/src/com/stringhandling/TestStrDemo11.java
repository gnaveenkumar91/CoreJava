package com.stringhandling;



public class TestStrDemo11 {

	public static void main(String[] args) {
		System.out.println("main method started");

		String[] names = { "Abhishek", "Tilak", "naveen", "Padmalatha", "Mallesh","Ramesh","Srikanth" };
                  
		for (String name : names) {
			if (name.toLowerCase().contains("a")) {
                System.out.println(name);
			}
		}
   
	}

}
