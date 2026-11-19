package com.collectionsframework;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {

	public static void main(String[] args) {

		// =========================================
		// Creating Queue Object
		// =========================================
		Queue<Integer> q =
				new LinkedList<>();



		// =========================================
		// add(E e)
		// Return Type : boolean
		// Purpose : Adds element
		// =========================================
		System.out.println("--------- add() ---------");

		System.out.println(q.add(10));

		System.out.println(q.add(20));

		System.out.println(q.add(30));

		System.out.println(q);



		// =========================================
		// offer(E e)
		// Return Type : boolean
		// Purpose : Adds element
		// =========================================
		System.out.println("--------- offer() ---------");

		System.out.println(q.offer(40));

		System.out.println(q);




		// =========================================
		// element()
		// Return Type : E
		// Purpose : Returns front element
		// =========================================
		System.out.println("--------- element() ---------");

		System.out.println(q.element());



		// =========================================
		// peek()
		// Return Type : E
		// Purpose : Returns front element
		// =========================================
		System.out.println("--------- peek() ---------");

		System.out.println(q.peek());



		// =========================================
		// remove()
		// Return Type : E
		// Purpose : Removes front element
		// =========================================
		System.out.println("--------- remove() ---------");

		System.out.println(q.remove());

		System.out.println(q);



		// =========================================
		// poll()
		// Return Type : E
		// Purpose : Removes front element
		// =========================================
		System.out.println("--------- poll() ---------");

		System.out.println(q.poll());

		System.out.println(q);



		// =========================================
		// size()
		// Return Type : int
		// Purpose : Returns size
		// =========================================
		System.out.println("--------- size() ---------");

		System.out.println(q.size());



		// =========================================
		// contains(Object o)
		// Return Type : boolean
		// Purpose : Checks element exists or not
		// =========================================
		System.out.println("--------- contains() ---------");

		System.out.println(q.contains(40));



		// =========================================
		// isEmpty()
		// Return Type : boolean
		// Purpose : Checks queue empty or not
		// =========================================
		System.out.println("--------- isEmpty() ---------");

		System.out.println(q.isEmpty());



		// =========================================
		// clear()
		// Return Type : void
		// Purpose : Removes all elements
		// =========================================
		System.out.println("--------- clear() ---------");

		q.clear();

		System.out.println(q);

	}

}
