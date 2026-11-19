package com.stringhandling;

import java.util.Arrays;

public class Anagrams {

	public static void main(String[] args) {
		String s1="race";
		String s2="care";
		s1=s1.toLowerCase();
		s2=s2.toLowerCase();
		if(s1.length()!=s2.length()) {
			System.out.println("NotAnagrams");
			return;
		}
		char[] c1=s1.toCharArray();
		char[] c2=s2.toCharArray();
		
		Arrays.sort(c1);
		Arrays.sort(c2);
		
		System.out.println(c1);
		System.out.println(c2);
		
		if(Arrays.equals(c1, c2)) {
			System.out.println("anagramsss");
		}
		else {
			System.out.println("not anagrams");
		}
		

	}

}
