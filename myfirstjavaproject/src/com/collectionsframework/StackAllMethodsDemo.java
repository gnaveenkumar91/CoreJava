package com.collectionsframework;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.Stack;

public class StackAllMethodsDemo {

	public static void main(String[] args) {

		System.out.println("========== STACK METHODS ==========");

		Stack<String> s = new Stack<>();

		// ------------------------------------------------
		// push(E item)
		// Purpose : Adds element at TOP
		// Return  : Element
		// ------------------------------------------------
		System.out.println("\n1. push(E item)");

		System.out.println(s.push("Java"));
		System.out.println(s.push("Spring"));
		System.out.println(s.push("React"));

		System.out.println(s);

		// ------------------------------------------------
		// peek()
		// Purpose : Gets TOP element without removing
		// Return  : Element
		// ------------------------------------------------
		System.out.println("\n2. peek()");

		System.out.println(s.peek());

		System.out.println(s);

		// ------------------------------------------------
		// pop()
		// Purpose : Removes TOP element
		// Return  : Removed Element
		// ------------------------------------------------
		System.out.println("\n3. pop()");

		System.out.println(s.pop());

		System.out.println(s);

		// ------------------------------------------------
		// empty()
		// Purpose : Checks stack empty or not
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n4. empty()");

		System.out.println(s.empty());

		// ------------------------------------------------
		// search(Object o)
		// Purpose : Searches position from TOP
		// Return  : int
		// ------------------------------------------------
		System.out.println("\n5. search(Object o)");

		s.push("Python");
		s.push("Angular");

		System.out.println(s);

		System.out.println(s.search("Angular"));
		System.out.println(s.search("Java"));
		System.out.println(s.search("AWS"));

		// ------------------------------------------------
		// add(E e)
		// Purpose : Adds element at end
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n6. add(E e)");

		System.out.println(s.add("Hibernate"));

		System.out.println(s);

		// ------------------------------------------------
		// add(index,element)
		// Purpose : Insert at specific index
		// Return  : void
		// ------------------------------------------------
		System.out.println("\n7. add(index,element)");

		s.add(1, "Microservices");

		System.out.println(s);

		// ------------------------------------------------
		// get(index)
		// Purpose : Gets element using index
		// Return  : Element
		// ------------------------------------------------
		System.out.println("\n8. get(index)");

		System.out.println(s.get(2));

		// ------------------------------------------------
		// set(index,element)
		// Purpose : Replaces element
		// Return  : Old Element
		// ------------------------------------------------
		System.out.println("\n9. set(index,element)");

		System.out.println(s.set(2, "AWS"));

		System.out.println(s);

		// ------------------------------------------------
		// remove(index)
		// Purpose : Removes using index
		// Return  : Removed Element
		// ------------------------------------------------
		System.out.println("\n10. remove(index)");

		System.out.println(s.remove(1));

		System.out.println(s);

		// ------------------------------------------------
		// remove(object)
		// Purpose : Removes object
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n11. remove(object)");

		System.out.println(s.remove("Hibernate"));

		System.out.println(s);

		// ------------------------------------------------
		// contains(object)
		// Purpose : Checks object exists or not
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n12. contains(object)");

		System.out.println(s.contains("Java"));
		System.out.println(s.contains("NodeJS"));

		// ------------------------------------------------
		// indexOf(object)
		// Purpose : First occurrence index
		// Return  : int
		// ------------------------------------------------
		System.out.println("\n13. indexOf(object)");

		s.push("Java");

		System.out.println(s);

		System.out.println(s.indexOf("Java"));

		// ------------------------------------------------
		// lastIndexOf(object)
		// Purpose : Last occurrence index
		// Return  : int
		// ------------------------------------------------
		System.out.println("\n14. lastIndexOf(object)");

		System.out.println(s.lastIndexOf("Java"));

		// ------------------------------------------------
		// size()
		// Purpose : Total elements count
		// Return  : int
		// ------------------------------------------------
		System.out.println("\n15. size()");

		System.out.println(s.size());

		// ------------------------------------------------
		// capacity()
		// Purpose : Internal storage capacity
		// Return  : int
		// ------------------------------------------------
		System.out.println("\n16. capacity()");

		System.out.println(s.capacity());

		// ------------------------------------------------
		// firstElement()
		// Purpose : Gets first element
		// Return  : Element
		// ------------------------------------------------
		System.out.println("\n17. firstElement()");

		System.out.println(s.firstElement());

		// ------------------------------------------------
		// lastElement()
		// Purpose : Gets last element
		// Return  : Element
		// ------------------------------------------------
		System.out.println("\n18. lastElement()");

		System.out.println(s.lastElement());

		// ------------------------------------------------
		// iterator()
		// Purpose : Forward traversal
		// Return  : Iterator
		// ------------------------------------------------
		System.out.println("\n19. iterator()");

		Iterator<String> itr = s.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		// ------------------------------------------------
		// listIterator()
		// Purpose : Forward + Backward traversal
		// Return  : ListIterator
		// ------------------------------------------------
		System.out.println("\n20. listIterator()");

		ListIterator<String> litr = s.listIterator();

		System.out.println("Forward Direction");

		while (litr.hasNext()) {
			System.out.println(litr.next());
		}

		System.out.println("Backward Direction");

		while (litr.hasPrevious()) {
			System.out.println(litr.previous());
		}

		// ------------------------------------------------
		// clear()
		// Purpose : Removes all elements
		// Return  : void
		// ------------------------------------------------
		System.out.println("\n21. clear()");

		s.clear();

		System.out.println(s);

		// ------------------------------------------------
		// empty()
		// Purpose : Checks empty or not
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n22. empty() after clear");

		System.out.println(s.empty());

		System.out.println("\n========== END ==========");
	}
}
