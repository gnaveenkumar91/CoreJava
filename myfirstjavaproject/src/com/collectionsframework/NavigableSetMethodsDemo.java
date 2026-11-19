package com.collectionsframework;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSetMethodsDemo {

	public static void main(String[] args) {

		// =========================================
		// Creating NavigableSet Object
		// =========================================
		NavigableSet<Integer> ns =
				new TreeSet<>();

		ns.add(10);
		ns.add(90);
		ns.add(30);
		ns.add(40);
		ns.add(50);

		System.out.println("NavigableSet : " + ns);



		// =========================================
		// lower(E e)
		// Return Type : E
		// Purpose : Returns greatest element
		// less than given element
		// =========================================
		System.out.println("--------- lower() ---------");

		System.out.println(ns.lower(30));



		// =========================================
		// higher(E e)
		// Return Type : E
		// Purpose : Returns smallest element
		// greater than given element
		// =========================================
		System.out.println("--------- higher() ---------");

		System.out.println(ns.higher(30));



		// =========================================
		// floor(E e)
		// Return Type : E
		// Purpose : Returns greatest element
		// less than or equal to given element
		// =========================================
		System.out.println("--------- floor() ---------");

		System.out.println(ns.floor(35));



		// =========================================
		// ceiling(E e)
		// Return Type : E
		// Purpose : Returns smallest element
		// greater than or equal to given element
		// =========================================
		System.out.println("--------- ceiling() ---------");

		System.out.println(ns.ceiling(35));



		// =========================================
		// pollFirst()
		// Return Type : E
		// Purpose : Removes and returns
		// first element
		// =========================================
		System.out.println("--------- pollFirst() ---------");

		System.out.println(ns.pollFirst());

		System.out.println(ns);



		// =========================================
		// pollLast()
		// Return Type : E
		// Purpose : Removes and returns
		// last element
		// =========================================
		System.out.println("--------- pollLast() ---------");

		System.out.println(ns.pollLast());

		System.out.println(ns);



		// =========================================
		// descendingSet()
		// Return Type : NavigableSet<E>
		// Purpose : Returns reverse order set
		// =========================================
		System.out.println("--------- descendingSet() ---------");

		System.out.println(ns.descendingSet());



		// =========================================
		// descendingIterator()
		// Return Type : Iterator<E>
		// Purpose : Reverse traversal
		// =========================================
		System.out.println("--------- descendingIterator() ---------");

		Iterator<Integer> dit =
				ns.descendingIterator();

		while(dit.hasNext()) {

			System.out.println(dit.next());

		}



		// =========================================
		// subSet(E from, boolean fromInclusive,
		// E to, boolean toInclusive)
		// Return Type : NavigableSet<E>
		// Purpose : Returns range of elements
		// =========================================
		System.out.println("--------- subSet() ---------");

		System.out.println(
				ns.subSet(20, true, 40, false)
		);



		// =========================================
		// headSet(E to, boolean inclusive)
		// Return Type : NavigableSet<E>
		// Purpose : Returns elements before value
		// =========================================
		System.out.println("--------- headSet() ---------");

		System.out.println(
				ns.headSet(40, true)
		);



		// =========================================
		// tailSet(E from, boolean inclusive)
		// Return Type : NavigableSet<E>
		// Purpose : Returns elements after value
		// =========================================
		System.out.println("--------- tailSet() ---------");

		System.out.println(
				ns.tailSet(20, false)
		);



		// =========================================
		// first()
		// Return Type : E
		// Purpose : Returns first element
		// =========================================
		System.out.println("--------- first() ---------");

		System.out.println(ns.first());



		// =========================================
		// last()
		// Return Type : E
		// Purpose : Returns last element
		// =========================================
		System.out.println("--------- last() ---------");

		System.out.println(ns.last());



		// =========================================
		// size()
		// Return Type : int
		// Purpose : Returns number of elements
		// =========================================
		System.out.println("--------- size() ---------");

		System.out.println(ns.size());



		// =========================================
		// contains(Object o)
		// Return Type : boolean
		// Purpose : Checks element exists or not
		// =========================================
		System.out.println("--------- contains() ---------");

		System.out.println(ns.contains(30));



		// =========================================
		// remove(Object o)
		// Return Type : boolean
		// Purpose : Removes given element
		// =========================================
		System.out.println("--------- remove() ---------");

		System.out.println(ns.remove(30));

		System.out.println(ns);



		// =========================================
		// clear()
		// Return Type : void
		// Purpose : Removes all elements
		// =========================================
		System.out.println("--------- clear() ---------");

		ns.clear();

		System.out.println(ns);

	}

}
