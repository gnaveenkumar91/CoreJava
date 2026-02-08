package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollection6 {

	public static void main(String[] args) {
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(10);
		c1.add(20);
		c1.add(30);

		Collection<Integer> c2 = new ArrayList<>();
		c2.add(20);
		c2.add(40);

		c1.retainAll(c2);

		System.out.println(c1);


	}

}
