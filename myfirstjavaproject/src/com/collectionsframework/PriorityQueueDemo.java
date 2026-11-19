package com.collectionsframework;

import java.util.Collections;
import java.util.PriorityQueue;

public class PriorityQueueDemo {

	public static void main(String[] args) {

		// =========================================
		// Creating PriorityQueue
		// =========================================
		PriorityQueue<Integer> pq =
				new PriorityQueue<>();



		// =========================================
		// add(E e)
		// Return Type : boolean
		// Purpose : Adds element
		// =========================================
		System.out.println("--------- add() ---------");

		pq.add(50);

		pq.add(10);

		pq.add(40);

		pq.add(20);

		pq.add(30);

		System.out.println(pq);



		// =========================================
		// offer(E e)
		// Return Type : boolean
		// Purpose : Adds element
		// =========================================
		System.out.println("--------- offer() ---------");

		System.out.println(
				pq.offer(5)
		);

		System.out.println(pq);



		// =========================================
		// peek()
		// Return Type : E
		// Purpose : Returns top priority element
		// =========================================
		System.out.println("--------- peek() ---------");

		System.out.println(pq.peek());



		// =========================================
		// element()
		// Return Type : E
		// Purpose : Returns top element
		// =========================================
		System.out.println("--------- element() ---------");

		System.out.println(pq.element());



		// =========================================
		// poll()
		// Return Type : E
		// Purpose : Removes top priority element
		// =========================================
		System.out.println("--------- poll() ---------");

		System.out.println(pq.poll());

		System.out.println(pq);



		// =========================================
		// remove()
		// Return Type : E
		// Purpose : Removes top element
		// =========================================
		System.out.println("--------- remove() ---------");

		System.out.println(pq.remove());

		System.out.println(pq);



		// =========================================
		// contains()
		// Return Type : boolean
		// Purpose : Checks element exists or not
		// =========================================
		System.out.println("--------- contains() ---------");

		System.out.println(
				pq.contains(30)
		);



		// =========================================
		// size()
		// Return Type : int
		// Purpose : Returns size
		// =========================================
		System.out.println("--------- size() ---------");

		System.out.println(pq.size());



		// =========================================
		// isEmpty()
		// Return Type : boolean
		// Purpose : Checks queue empty or not
		// =========================================
		System.out.println("--------- isEmpty() ---------");

		System.out.println(pq.isEmpty());



		// =========================================
		// clear()
		// Return Type : void
		// Purpose : Removes all elements
		// =========================================
		System.out.println("--------- clear() ---------");

		pq.clear();

		System.out.println(pq);
	System.out.println("----------------------------------");	
		PriorityQueue<Integer> p =
				new PriorityQueue<>(
					Collections.reverseOrder()
				);

			p.add(50);
			p.add(10);
			p.add(30);
			p.add(20);

			System.out.println(p);



			// maximum element
			System.out.println(
					"MAX = " + p.peek()
			);
			
			

	}

}
