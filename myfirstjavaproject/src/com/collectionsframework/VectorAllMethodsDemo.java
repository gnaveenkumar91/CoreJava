package com.collectionsframework;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class VectorAllMethodsDemo {

	public static void main(String[] args) {

		System.out.println("========== VECTOR METHODS ==========");

		Vector<String> v = new Vector<>();

		// ------------------------------------------------
		// add(E e)
		// Purpose : Adds element at end
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n1. add(E e)");

		System.out.println(v.add("Java"));
		System.out.println(v.add("Spring"));
		System.out.println(v.add("React"));

		System.out.println(v);

		// ------------------------------------------------
		// add(index,element)
		// Purpose : Insert at specific index
		// Return  : void
		// ------------------------------------------------
		System.out.println("\n2. add(index,element)");

		v.add(1, "Python");

		System.out.println(v);

		// ------------------------------------------------
		// addElement(E e)
		// Purpose : Adds element
		// Return  : void
		// ------------------------------------------------
		System.out.println("\n3. addElement(E e)");

		v.addElement("Angular");

		System.out.println(v);

		// ------------------------------------------------
		// get(index)
		// Purpose : Gets element using index
		// Return  : Element
		// ------------------------------------------------
		System.out.println("\n4. get(index)");

		System.out.println(v.get(2));

		// ------------------------------------------------
		// firstElement()
		// Purpose : Gets first element
		// Return  : Element
		// ------------------------------------------------
		System.out.println("\n5. firstElement()");

		System.out.println(v.firstElement());

		// ------------------------------------------------
		// lastElement()
		// Purpose : Gets last element
		// Return  : Element
		// ------------------------------------------------
		System.out.println("\n6. lastElement()");

		System.out.println(v.lastElement());

		// ------------------------------------------------
		// set(index,element)
		// Purpose : Replaces element
		// Return  : Old element
		// ------------------------------------------------
		System.out.println("\n7. set(index,element)");

		System.out.println(v.set(2, "Hibernate"));

		System.out.println(v);

		// ------------------------------------------------
		// remove(index)
		// Purpose : Removes using index
		// Return  : Removed element
		// ------------------------------------------------
		System.out.println("\n8. remove(index)");

		System.out.println(v.remove(1));

		System.out.println(v);

		// ------------------------------------------------
		// remove(object)
		// Purpose : Removes object
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n9. remove(object)");

		System.out.println(v.remove("Angular"));

		System.out.println(v);

		// ------------------------------------------------
		// removeElement(object)
		// Purpose : Removes object
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n10. removeElement(object)");

		System.out.println(v.removeElement("React"));

		System.out.println(v);

		// ------------------------------------------------
		// size()
		// Purpose : Total elements count
		// Return  : int
		// ------------------------------------------------
		System.out.println("\n11. size()");

		System.out.println(v.size());

		// ------------------------------------------------
		// capacity()
		// Purpose : Current internal capacity
		// Return  : int
		// ------------------------------------------------
		System.out.println("\n12. capacity()");

		System.out.println(v.capacity());

		// ------------------------------------------------
		// contains(object)
		// Purpose : Checks object exists or not
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n13. contains(object)");

		System.out.println(v.contains("Java"));
		System.out.println(v.contains("AWS"));

		// ------------------------------------------------
		// indexOf(object)
		// Purpose : First occurrence index
		// Return  : int
		// ------------------------------------------------
		System.out.println("\n14. indexOf(object)");

		v.add("Java");

		System.out.println(v);

		System.out.println(v.indexOf("Java"));

		// ------------------------------------------------
		// lastIndexOf(object)
		// Purpose : Last occurrence index
		// Return  : int
		// ------------------------------------------------
		System.out.println("\n15. lastIndexOf(object)");

		System.out.println(v.lastIndexOf("Java"));

		// ------------------------------------------------
		// isEmpty()
		// Purpose : Checks empty or not
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n16. isEmpty()");

		System.out.println(v.isEmpty());

		// ------------------------------------------------
		// subList(from,to)
		// Purpose : Creates sub list
		// Return  : List
		// ------------------------------------------------
		System.out.println("\n17. subList(from,to)");

		System.out.println(v.subList(0, 2));

		// ------------------------------------------------
		// iterator()
		// Purpose : Forward traversal
		// Return  : Iterator
		// ------------------------------------------------
		System.out.println("\n18. iterator()");

		Iterator<String> itr = v.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		// ------------------------------------------------
		// listIterator()
		// Purpose : Forward + Backward traversal
		// Return  : ListIterator
		// ------------------------------------------------
		System.out.println("\n19. listIterator()");

		ListIterator<String> litr = v.listIterator();

		System.out.println("Forward Direction");

		while (litr.hasNext()) {
			System.out.println(litr.next());
		}

		System.out.println("Backward Direction");

		while (litr.hasPrevious()) {
			System.out.println(litr.previous());
		}

		// ------------------------------------------------
		// elements()
		// Purpose : Enumeration traversal
		// Return  : Enumeration
		// ------------------------------------------------
		System.out.println("\n20. elements()");

		Enumeration<String> e = v.elements();

		while (e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}

		// ------------------------------------------------
		// toArray()
		// Purpose : Converts vector to array
		// Return  : Object[]
		// ------------------------------------------------
		System.out.println("\n21. toArray()");

		Object[] arr = v.toArray();

		for (Object obj : arr) {
			System.out.println(obj);
		}

		// ------------------------------------------------
		// ensureCapacity()
		// Purpose : Increases capacity
		// Return  : void
		// ------------------------------------------------
		System.out.println("\n22. ensureCapacity()");

		v.ensureCapacity(50);

		System.out.println(v.capacity());

		// ------------------------------------------------
		// trimToSize()
		// Purpose : Removes extra capacity
		// Return  : void
		// ------------------------------------------------
		System.out.println("\n23. trimToSize()");

		v.trimToSize();

		System.out.println(v.capacity());

		// ------------------------------------------------
		// removeAllElements()
		// Purpose : Removes all elements
		// Return  : void
		// ------------------------------------------------
		System.out.println("\n24. removeAllElements()");

		v.removeAllElements();

		System.out.println(v);

		// ------------------------------------------------
		// isEmpty()
		// Purpose : Checks empty or not
		// Return  : boolean
		// ------------------------------------------------
		System.out.println("\n25. isEmpty() after clear");

		System.out.println(v.isEmpty());

		System.out.println("\n========== END ==========");
	}
}
