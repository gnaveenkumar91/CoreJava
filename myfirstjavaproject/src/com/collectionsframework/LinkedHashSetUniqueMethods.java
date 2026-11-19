package com.collectionsframework;

import java.util.LinkedHashSet;
import java.util.Spliterator;

public class LinkedHashSetUniqueMethods {

	public static void main(String[] args) {

		// =========================================
		// LinkedHashSet Object Creation
		// =========================================
		LinkedHashSet<String> lhs =
				new LinkedHashSet<>();

		lhs.add("Java");
		lhs.add("Spring");
		lhs.add("Hibernate");



		// =========================================
		// clone()
		// Return Type : Object
		// Purpose : Creates duplicate copy
		// =========================================
		System.out.println("--------- clone() ---------");

		LinkedHashSet<String> copy =
				(LinkedHashSet<String>) lhs.clone();

		System.out.println("Original Set : " + lhs);

		System.out.println("Cloned Set : " + copy);



		// =========================================
		// spliterator()
		// Return Type : Spliterator<E>
		// Purpose : Traversing elements
		// =========================================
		System.out.println("--------- spliterator() ---------");

		Spliterator<String> sp =
				lhs.spliterator();

		sp.forEachRemaining(System.out::println);



		// =========================================
		// LinkedHashSet()
		// Default Constructor
		// Purpose : Creates empty LinkedHashSet
		// =========================================
		System.out.println("--------- LinkedHashSet() ---------");

		LinkedHashSet<Integer> l1 =
				new LinkedHashSet<>();

		l1.add(10);
		l1.add(20);

		System.out.println(l1);



		// =========================================
		// LinkedHashSet(int capacity)
		// Purpose : Creates LinkedHashSet
		// with custom capacity
		// =========================================
		System.out.println("--------- LinkedHashSet(int capacity) ---------");

		LinkedHashSet<Integer> l2 =
				new LinkedHashSet<>(50);

		l2.add(100);
		l2.add(200);

		System.out.println(l2);



		// =========================================
		// LinkedHashSet(int capacity,float loadFactor)
		// Purpose : Creates LinkedHashSet
		// with capacity and load factor
		// =========================================
		System.out.println("--------- LinkedHashSet(capacity,loadFactor) ---------");

		LinkedHashSet<Integer> l3 =
				new LinkedHashSet<>(100, 0.75f);

		l3.add(500);
		l3.add(600);

		System.out.println(l3);



		// =========================================
		// LinkedHashSet(Collection c)
		// Purpose : Creates LinkedHashSet
		// from another collection
		// =========================================
		System.out.println("--------- LinkedHashSet(Collection c) ---------");

		LinkedHashSet<String> l4 =
				new LinkedHashSet<>(lhs);

		System.out.println(l4);

	}

}