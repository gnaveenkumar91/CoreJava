package com.stringhandling;

public class TestStrDemo25 {

	public static void main(String[] args) {
		
		String s1="Hello naveen How  are you";
		//beginIndex the beginning index, inclusive.
		//endIndex the ending index, exclusive
		System.out.println(s1.substring(5));// naveen How  are you
	    System.out.println(s1.substring(0,4));//Hell
	    
	    System.out.println(s1.subSequence(0, 4));//Hell
	}

}
