package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionMethodsDemo {

	public static void main(String[] args) {

		// ===============================
		// 1. Creating Collection
		// ===============================

		Collection<Integer> c1 = new ArrayList<>();


		// ===============================
		// 2. add()
		// Adds single element
		// Return type : boolean
		// ===============================

		System.out.println(c1.add(10));
		System.out.println(c1.add(20));
		System.out.println(c1.add(30));

		System.out.println("c1 : " + c1);



		// ===============================
		// 3. size()
		// Returns number of elements
		// Return type : int
		// ===============================

		System.out.println("Size : " + c1.size());



		// ===============================
		// 4. contains()
		// Checks element exists or not
		// Return type : boolean
		// ===============================

		System.out.println(c1.contains(20));//true
		System.out.println(c1.contains(100));//false



		// ===============================
		// 5. isEmpty()
		// Checks collection empty or not
		// Return type : boolean
		// ===============================

		System.out.println(c1.isEmpty());//false



		// ===============================
		// 6. iterator()
		// Used to traverse elements
		// Return type : Iterator
		// ===============================

		Iterator<Integer> it = c1.iterator();

		while(it.hasNext()) {

			Integer n = it.next();

			System.out.println(n);
		}

       System.out.println("------------------------");

		// ===============================
		// 7. toArray()
		// Converts collection to array
		// Return type : Object[]
		// ===============================

		Object[] arr = c1.toArray();

		for(Object x : arr) {
			System.out.println(x);
		}



		// ===============================
		// 8. remove()
		// Removes one element
		// Return type : boolean
		// ===============================

		System.out.println(c1.remove(20));

		System.out.println(c1);



		// ===============================
		// 9. addAll()
		// Adds another collection
		// Return type : boolean
		// ===============================

		Collection<Integer> c2 = new ArrayList<>();

		c2.add(100);
		c2.add(200);

		System.out.println(c1.addAll(c2));

		System.out.println(c1);



		// ===============================
		// 10. containsAll()
		// Checks all elements exist
		// Return type : boolean
		// ===============================

		System.out.println(c1.containsAll(c2));



		// ===============================
		// 11. removeAll()
		// Removes matching elements
		// Return type : boolean
		// ===============================

		System.out.println(c1.removeAll(c2));

		System.out.println(c1);


  System.out.println("**********************");
		// ===============================
		// 12. retainAll()
		// Keeps common elements
		// Return type : boolean
		// ===============================

		Collection<Integer> c3 = new ArrayList<>();

		c3.add(10);
		c3.add(30);
		c3.add(50);

		Collection<Integer> c4 = new ArrayList<>();

		c4.add(30);
		c4.add(70);

		System.out.println(c3.retainAll(c4));

		System.out.println(c3);



		// ===============================
		// 13. equals()
		// Compares collections
		// Return type : boolean
		// ===============================

		Collection<Integer> c5 = new ArrayList<>();

		c5.add(30);

		System.out.println(c3.equals(c5));



		// ===============================
		// 14. hashCode()
		// Returns hash value
		// Return type : int
		// ===============================

		System.out.println(c3.hashCode());



		// ===============================
		// 15. clear()
		// Removes all elements
		// Return type : void
		// ===============================

		c1.clear();

		System.out.println(c1);


System.out.println("-----------------------");
		// ===============================
		// 16. stream()  (Java 8)
		// Creates stream object
		// Return type : Stream
		// ===============================

		c5.stream().forEach(System.out::println);

	}

}
