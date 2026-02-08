package com.stringhandling;

import java.util.Arrays;

//anagram
public class TestStrDemo26 {

	public static void main(String[] args) {
		String s1 = "race";
		String s2 = "Care";
		// conversting string to lowercase
		s1 = s1.toLowerCase();
		s2 = s2.toLowerCase();
		// check two strings are equal or not
		// if the two String are not equal its not anagram
		if (s1.length() != s2.length()) {
			System.out.println("both are not anagram");
			return;
		}
		// converting string to array of character
		char[] ch1 = s1.toCharArray();
		char[] ch2 = s2.toCharArray();

		// sort the array

		Arrays.sort(ch1);
		Arrays.sort(ch2);

		System.out.println(ch1);
		System.out.println(ch2);

		if (Arrays.equals(ch1, ch2)) {
			System.out.println("rhe given string is anagram");
		} else {
			System.out.println("the given string is not anagram");
		}

	}

}
