package com.collectionsframework;

import java.util.Stack;

public class StackSpecialMethodsDemo {

	public static void main(String[] args) {

		System.out.println("========== STACK SPECIAL METHODS ==========");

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

		System.out.println("Angular Position : " + s.search("Angular"));

		System.out.println("Java Position : " + s.search("Java"));

		System.out.println("AWS Position : " + s.search("AWS"));//-1

		System.out.println("\n========== END ==========");
	}
}