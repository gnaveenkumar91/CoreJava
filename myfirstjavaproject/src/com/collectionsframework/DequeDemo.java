package com.collectionsframework;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeDemo {

	public static void main(String[] args) {

		// =========================================
		// Creating Deque
		// =========================================
		Deque<Integer> dq =
				new ArrayDeque<>();



		// =========================================
		// addFirst()
		// Return Type : void
		// Purpose : Adds element at front
		// =========================================
		System.out.println("--------- addFirst() ---------");

		dq.addFirst(20);

		dq.addFirst(10);

		System.out.println(dq);



		// =========================================
		// addLast()
		// Return Type : void
		// Purpose : Adds element at rear
		// =========================================
		System.out.println("--------- addLast() ---------");

		dq.addLast(30);

		dq.addLast(40);

		System.out.println(dq);



		// =========================================
		// offerFirst()
		// Return Type : boolean
		// Purpose : Adds front safely
		// =========================================
		System.out.println("--------- offerFirst() ---------");

		System.out.println(
				dq.offerFirst(5)
		);

		System.out.println(dq);



		// =========================================
		// offerLast()
		// Return Type : boolean
		// Purpose : Adds rear safely
		// =========================================
		System.out.println("--------- offerLast() ---------");

		System.out.println(
				dq.offerLast(50)
		);

		System.out.println(dq);



		// =========================================
		// getFirst()
		// Return Type : E
		// Purpose : Returns first element
		// =========================================
		System.out.println("--------- getFirst() ---------");

		System.out.println(
				dq.getFirst()
		);



		// =========================================
		// getLast()
		// Return Type : E
		// Purpose : Returns last element
		// =========================================
		System.out.println("--------- getLast() ---------");

		System.out.println(
				dq.getLast()
		);



		// =========================================
		// peekFirst()
		// Return Type : E
		// Purpose : Views first element
		// =========================================
		System.out.println("--------- peekFirst() ---------");

		System.out.println(
				dq.peekFirst()
		);



		// =========================================
		// peekLast()
		// Return Type : E
		// Purpose : Views last element
		// =========================================
		System.out.println("--------- peekLast() ---------");

		System.out.println(
				dq.peekLast()
		);



		// =========================================
		// removeFirst()
		// Return Type : E
		// Purpose : Removes first element
		// =========================================
		System.out.println("--------- removeFirst() ---------");

		System.out.println(
				dq.removeFirst()
		);

		System.out.println(dq);



		// =========================================
		// removeLast()
		// Return Type : E
		// Purpose : Removes last element
		// =========================================
		System.out.println("--------- removeLast() ---------");

		System.out.println(
				dq.removeLast()
		);

		System.out.println(dq);



		// =========================================
		// pollFirst()
		// Return Type : E
		// Purpose : Removes first safely
		// =========================================
		System.out.println("--------- pollFirst() ---------");

		System.out.println(
				dq.pollFirst()
		);

		System.out.println(dq);



		// =========================================
		// pollLast()
		// Return Type : E
		// Purpose : Removes last safely
		// =========================================
		System.out.println("--------- pollLast() ---------");

		System.out.println(
				dq.pollLast()
		);

		System.out.println(dq);

	}

}