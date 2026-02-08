package com.collectionsframework;

import java.util.ArrayList;

//Write a Java program to find duplicate elements , unique elements and most repeated elements in the given Array List.
//Input:- [1, 2, 2, 3, 4, 5, 3, 6, 7, 2]
public class TestDemoLab3 {

	public static void main(String[] args) {

		ArrayList<Integer> n = new ArrayList();
		n.add(1);
		n.add(2);
		n.add(2);
		n.add(3);
		n.add(4);
		n.add(5);
		n.add(3);
		n.add(6);
		n.add(7);
		n.add(2);
		System.out.println(n);

		ArrayList<Integer> duplicates = new ArrayList();
		ArrayList<Integer> unique = new ArrayList();
		ArrayList<Integer> mostRepeated = new ArrayList();
		int maxCount = 0;
		for (int i = 0; i < n.size(); i++) {
			int count = 0;
			for (int j = 0; j < n.size(); j++) {
				if (n.get(i).equals(n.get(j))) {
					count++;
				}
			}
			if (count > 1 && !duplicates.contains(n.get(i))) {
				duplicates.add(n.get(i));
			}
			if (count == 1) {
				unique.add(n.get(i));
			}
			if (count > maxCount) {
				maxCount = count;
			}

		}
		for (int i = 0; i < n.size(); i++) {
			int count = 0;
			for (int j = 0; j < n.size(); j++) {
				if (n.get(i).equals(n.get(j))) {
					count++;
				}
			}
			if (maxCount == count && !mostRepeated.contains(n.get(i))) {
				mostRepeated.add(n.get(i));
			}
		}
		    System.out.println("Duplicate elements:- " + duplicates);
	        System.out.println("Unique elements:- " + unique);
	        System.out.println("Most repeated element:- " + mostRepeated);
	}

}
