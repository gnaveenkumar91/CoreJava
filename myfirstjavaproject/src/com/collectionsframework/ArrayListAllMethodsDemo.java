package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListAllMethodsDemo {

	public static void main(String[] args) {

		System.out.println("========== ARRAYLIST METHODS ==========");

		ArrayList<String> al = new ArrayList<>();

		// ------------------------------------------------
		// add(E e)
		// Purpose : Adds element at end
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n1. add(E e)");
		System.out.println(al.add("Java"));
		System.out.println(al.add("Spring"));
		System.out.println(al.add("React"));
		System.out.println(al);

		// ------------------------------------------------
		// add(index,element)
		// Purpose : Insert at specific index
		// Return  : void
		// ------------------------------------------------
		System.out.println("\n2. add(index,element)");
		al.add(1, "Python");
		System.out.println(al);

		// ------------------------------------------------
		// get(index)
		// Purpose : Get element at index
		// Return  : Element
		// ------------------------------------------------
		System.out.println("\n3. get(index)");
		System.out.println(al.get(2));

		// ------------------------------------------------
		// set(index,element)
		// Purpose : Replace element
		// Return  : old element
		// ------------------------------------------------
		System.out.println("\n4. set(index,element)");
		System.out.println(al.set(2, "Hibernate"));
		System.out.println(al);

		// ------------------------------------------------
		// remove(index)
		// Purpose : Remove using index
		// Return  : removed element
		// ------------------------------------------------
		System.out.println("\n5. remove(index)");
		System.out.println(al.remove(1));
		System.out.println(al);

		// ------------------------------------------------
		// remove(object)
		// Purpose : Remove object
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n6. remove(object)");
		System.out.println(al.remove("React"));
		System.out.println(al);

		// ------------------------------------------------
		// size()
		// Purpose : Total elements count
		// Return  : int
		// ------------------------------------------------
		System.out.println("\n7. size()");
		System.out.println(al.size());

		// ------------------------------------------------
		// contains(object)
		// Purpose : Checks element exists or not
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n8. contains(object)");
		System.out.println(al.contains("Java"));
		System.out.println(al.contains("NodeJS"));

		// ------------------------------------------------
		// indexOf(object)
		// Purpose : First occurrence index
		// Return  : int
		// ------------------------------------------------
		System.out.println("\n9. indexOf(object)");
		al.add("Java");
		System.out.println(al);
		System.out.println(al.indexOf("Java"));

		// ------------------------------------------------
		// lastIndexOf(object)
		// Purpose : Last occurrence index
		// Return  : int
		// ------------------------------------------------
		System.out.println("\n10. lastIndexOf(object)");
		System.out.println(al.lastIndexOf("Java"));

		// ------------------------------------------------
		// isEmpty()
		// Purpose : Checks empty or not
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n11. isEmpty()");
		System.out.println(al.isEmpty());

		// ------------------------------------------------
		// subList(from,to)
		// Purpose : Creates sub list
		// Return  : List
		// ------------------------------------------------
		System.out.println("\n12. subList(from,to)");
		System.out.println(al.subList(0, 2));

		// ------------------------------------------------
		// iterator()
		// Purpose : Forward traversal
		// Return  : Iterator
		// ------------------------------------------------
		System.out.println("\n13. iterator()");
		Iterator<String> itr = al.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		// ------------------------------------------------
		// listIterator()
		// Purpose : Forward + Backward traversal
		// Return  : ListIterator
		// ------------------------------------------------
		System.out.println("\n14. listIterator()");

		ListIterator<String> litr = al.listIterator();

		System.out.println("Forward Direction");

		while (litr.hasNext()) {
			System.out.println(litr.next());
		}

		System.out.println("Backward Direction");

		while (litr.hasPrevious()) {
			System.out.println(litr.previous());
		}

		// ------------------------------------------------
		// toArray()
		// Purpose : Converts list to array
		// Return  : Object[]
		// ------------------------------------------------
		System.out.println("\n15. toArray()");

		Object[] arr = al.toArray();

		for (Object obj : arr) {
			System.out.println(obj);
		}

		// ------------------------------------------------
		// addAll(collection)
		// Purpose : Adds another collection
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n16. addAll(collection)");

		ArrayList<String> al2 = new ArrayList<>();
		al2.add("Microservices");
		al2.add("AWS");

		System.out.println(al.addAll(al2));
		System.out.println(al);

		// ------------------------------------------------
		// removeAll(collection)
		// Purpose : Removes matching elements
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n17. removeAll(collection)");

		ArrayList<String> removeList = new ArrayList<>();
		removeList.add("AWS");

		System.out.println(al.removeAll(removeList));
		System.out.println(al);

		// ------------------------------------------------
		// retainAll(collection)
		// Purpose : Keeps common elements only
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n18. retainAll(collection)");

		ArrayList<String> retainList = new ArrayList<>();
		retainList.add("Java");

		System.out.println(al.retainAll(retainList));
		System.out.println(al);

		// ------------------------------------------------
		// clear()
		// Purpose : Removes all elements
		// Return  : void
		// ------------------------------------------------
		System.out.println("\n19. clear()");

		al.clear();
		System.out.println(al);

		// ------------------------------------------------
		// isEmpty()
		// Purpose : Checks empty or not
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n20. isEmpty()");
		System.out.println(al.isEmpty());

		// ------------------------------------------------
		// clone()
		// Purpose : Creates duplicate object
		// Return  : Object
		// ------------------------------------------------
		System.out.println("\n21. clone()");

		ArrayList<String> cloneList = new ArrayList<>();
		cloneList.add("A");
		cloneList.add("B");

		System.out.println(cloneList.clone());

		// ------------------------------------------------
		// sort()
		// Purpose : Sort elements
		// Return  : void
		// ------------------------------------------------
		System.out.println("\n22. sort()");

		ArrayList<Integer> nums = new ArrayList<>();

		nums.add(50);
		nums.add(10);
		nums.add(90);
		nums.add(30);

		Collections.sort(nums);

		System.out.println(nums);

		// ------------------------------------------------
		// ensureCapacity()
		// Purpose : Increases capacity
		// Return  : void
		// ------------------------------------------------
		System.out.println("\n23. ensureCapacity()");
		ArrayList<Integer> cap = new ArrayList<>();
		cap.ensureCapacity(100);
		System.out.println("Capacity increased internally");

		// ------------------------------------------------
		// trimToSize()
		// Purpose : Reduces capacity to current size
		// Return  : void
		// ------------------------------------------------
		System.out.println("\n24. trimToSize()");
		cap.trimToSize();
		System.out.println("Extra capacity removed");

		System.out.println("\n========== END ==========");
	}
}