package com.collectionsframework;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetMethodsDemo {

	public static void main(String[] args) {

		// ==========================================
		// Creating Set Object
		// ==========================================
		Set<String> set = new HashSet<>();


		// ==========================================
		// add(E e)
		// Return Type : boolean
		// Purpose : Adds element if not duplicate
		// ==========================================
		System.out.println("--------- add() ---------");

		boolean a1 = set.add("Java");
		System.out.println("Adding Java : " + a1);

		boolean a2 = set.add("Spring");
		System.out.println("Adding Spring : " + a2);

		boolean a3 = set.add("Java");
		System.out.println("Adding Duplicate Java : " + a3);

		System.out.println(set);



		// ==========================================
		// size()
		// Return Type : int
		// Purpose : Returns number of elements
		// ==========================================
		System.out.println("--------- size() ---------");

		int size = set.size();
		System.out.println("Set Size : " + size);



		// ==========================================
		// contains(Object o)
		// Return Type : boolean
		// Purpose : Checks element exists or not
		// ==========================================
		System.out.println("--------- contains() ---------");

		boolean c1 = set.contains("Java");
		System.out.println("Contains Java : " + c1);

		boolean c2 = set.contains("Python");
		System.out.println("Contains Python : " + c2);



		// ==========================================
		// isEmpty()
		// Return Type : boolean
		// Purpose : Checks set empty or not
		// ==========================================
		System.out.println("--------- isEmpty() ---------");

		boolean empty = set.isEmpty();
		System.out.println("Is Set Empty : " + empty);



		// ==========================================
		// remove(Object o)
		// Return Type : boolean
		// Purpose : Removes specified element
		// ==========================================
		System.out.println("--------- remove() ---------");

		boolean r1 = set.remove("Spring");
		System.out.println("Removing Spring : " + r1);

		boolean r2 = set.remove("React");
		System.out.println("Removing React : " + r2);

		System.out.println(set);



		// ==========================================
		// iterator()
		// Return Type : Iterator<E>
		// Purpose : Used to traverse elements
		// ==========================================
		System.out.println("--------- iterator() ---------");

		Iterator<String> it = set.iterator();

		while(it.hasNext()) {
			System.out.println(it.next());
		}



		// ==========================================
		// addAll(Collection c)
		// Return Type : boolean
		// Purpose : Adds all elements from another set
		// ==========================================
		System.out.println("--------- addAll() ---------");

		Set<String> set2 = new HashSet<>();
		set2.add("Hibernate");
		set2.add("Microservices");

		boolean addall = set.addAll(set2);

		System.out.println("addAll Result : " + addall);
		System.out.println(set);



		// ==========================================
		// containsAll(Collection c)
		// Return Type : boolean
		// Purpose : Checks all elements exist or not
		// ==========================================
		System.out.println("--------- containsAll() ---------");

		boolean ca = set.containsAll(set2);

		System.out.println("containsAll Result : " + ca);



		// ==========================================
		// removeAll(Collection c)
		// Return Type : boolean
		// Purpose : Removes all matching elements
		// ==========================================
		System.out.println("--------- removeAll() ---------");

		boolean ra = set.removeAll(set2);

		System.out.println("removeAll Result : " + ra);
		System.out.println(set);



		// ==========================================
		// retainAll(Collection c)
		// Return Type : boolean
		// Purpose : Keeps only matching elements
		// ==========================================
		System.out.println("--------- retainAll() ---------");

		Set<String> set3 = new HashSet<>();
		set3.add("Java");
		set3.add("AWS");

		boolean retain = set.retainAll(set3);

		System.out.println("retainAll Result : " + retain);
		System.out.println(set);



		// ==========================================
		// toArray()
		// Return Type : Object[]
		// Purpose : Converts set into array
		// ==========================================
		System.out.println("--------- toArray() ---------");

		Object[] arr = set.toArray();

		for(Object obj : arr) {
			System.out.println(obj);
		}



		// ==========================================
		// clear()
		// Return Type : void
		// Purpose : Removes all elements
		// ==========================================
		System.out.println("--------- clear() ---------");

		set.clear();

		System.out.println(set);



		// ==========================================
		// equals(Object o)
		// Return Type : boolean
		// Purpose : Compares two sets
		// ==========================================
		System.out.println("--------- equals() ---------");

		Set<Integer> s1 = new HashSet<>();
		s1.add(10);
		s1.add(20);

		Set<Integer> s2 = new HashSet<>();
		s2.add(20);
		s2.add(10);

		boolean eq = s1.equals(s2);

		System.out.println("Equals Result : " + eq);



		// ==========================================
		// hashCode()
		// Return Type : int
		// Purpose : Returns hashcode of set
		// ==========================================
		System.out.println("--------- hashCode() ---------");

		int hc = s1.hashCode();

		System.out.println("HashCode : " + hc);

	}

}