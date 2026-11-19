package com.collectionsframework;

import java.util.HashSet;
import java.util.Spliterator;

public class HashSetUniqueMethods {

	public static void main(String[] args) {

		// =========================================
		// HashSet Object Creation
		// =========================================
		HashSet<String> hs = new HashSet<>();

		hs.add("Java");
		hs.add("Spring");
		hs.add("Hibernate");



		// =========================================
		// clone()
		// Return Type : Object
		// Purpose : Creates duplicate copy
		// =========================================
		System.out.println("--------- clone() ---------");

		HashSet<String> copy =
				(HashSet<String>) hs.clone();

		System.out.println("Original HashSet : " + hs);

		System.out.println("Cloned HashSet : " + copy);



		// =========================================
		// spliterator()
		// Return Type : Spliterator<E>
		// Purpose : Traversing elements
		// =========================================
		System.out.println("--------- spliterator() ---------");

		Spliterator<String> sp = hs.spliterator();

		sp.forEachRemaining(System.out::println);



		// =========================================
		// HashSet()
		// Default Constructor
		// Purpose : Creates empty HashSet
		// =========================================
		System.out.println("--------- HashSet() ---------");

		HashSet<Integer> h1 = new HashSet<>();

		h1.add(10);
		h1.add(20);

		System.out.println(h1);



		// =========================================
		// HashSet(int capacity)
		// Purpose : Creates HashSet with capacity
		// =========================================
		System.out.println("--------- HashSet(int capacity) ---------");

		HashSet<Integer> h2 = new HashSet<>(50);

		h2.add(100);
		h2.add(200);

		System.out.println(h2);



		// =========================================
		// HashSet(int capacity,float loadFactor)
		// Purpose : Creates HashSet with capacity
		// and load factor
		// =========================================
		System.out.println("--------- HashSet(capacity,loadFactor) ---------");

		HashSet<Integer> h3 =
				new HashSet<>(100, 0.75f);

		h3.add(500);
		h3.add(600);

		System.out.println(h3);



		// =========================================
		// HashSet(Collection c)
		// Purpose : Creates HashSet from collection
		// =========================================
		System.out.println("--------- HashSet(Collection c) ---------");

		HashSet<String> h4 =
				new HashSet<>(hs);

		System.out.println(h4);

	}

}
