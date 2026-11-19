package com.collectionsframework;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class MaximumOcuurences {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the string");
		String str = sc.next();
		Map<Character, Integer> map = new LinkedHashMap<>();
		char[] ch = str.toCharArray();
		for (char c : ch) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}

		}
		// System.out.println(map);
		Set<Entry<Character, Integer>> entries = map.entrySet();
		for (Entry<Character, Integer> entry : entries) {
			System.out.println(entry.getKey() + "->" + entry.getValue());
		}
		int max = 0;
		char maxChar = ' ';

		for (Entry<Character, Integer> entry : entries) {
			if(entry.getValue()>max) {
				max = entry.getValue();
				maxChar=entry.getKey();
			}

		}
		 System.out.println("\nMaximum occurring character: " + maxChar);
	        System.out.println("Maximum count: " + max);
	}

}
