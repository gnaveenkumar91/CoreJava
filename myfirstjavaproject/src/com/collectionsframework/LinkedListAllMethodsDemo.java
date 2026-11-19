package com.collectionsframework;

	import java.util.Iterator;
	import java.util.LinkedList;
	import java.util.ListIterator;

	public class LinkedListAllMethodsDemo {

		public static void main(String[] args) {

			System.out.println("========== LINKEDLIST METHODS ==========");

			LinkedList<String> ll = new LinkedList<>();

			// ------------------------------------------------
			// add(E e)
			// Purpose : Adds element at end
			// Return  : boolean
			// ------------------------------------------------
			System.out.println("\n1. add(E e)");

			System.out.println(ll.add("Java"));
			System.out.println(ll.add("Spring"));
			System.out.println(ll.add("React"));

			System.out.println(ll);

			// ------------------------------------------------
			// addFirst(E e)
			// Purpose : Adds element at beginning
			// Return  : void
			// ------------------------------------------------
			System.out.println("\n2. addFirst(E e)");

			ll.addFirst("Python");

			System.out.println(ll);

			// ------------------------------------------------
			// addLast(E e)
			// Purpose : Adds element at end
			// Return  : void
			// ------------------------------------------------
			System.out.println("\n3. addLast(E e)");

			ll.addLast("Angular");

			System.out.println(ll);

			// ------------------------------------------------
			// get(index)
			// Purpose : Gets element using index
			// Return  : Element
			// ------------------------------------------------
			System.out.println("\n4. get(index)");

			System.out.println(ll.get(2));

			// ------------------------------------------------
			// getFirst()
			// Purpose : Gets first element
			// Return  : Element
			// ------------------------------------------------
			System.out.println("\n5. getFirst()");

			System.out.println(ll.getFirst());

			// ------------------------------------------------
			// getLast()
			// Purpose : Gets last element
			// Return  : Element
			// ------------------------------------------------
			System.out.println("\n6. getLast()");

			System.out.println(ll.getLast());

			// ------------------------------------------------
			// set(index,element)
			// Purpose : Replaces element
			// Return  : Old element
			// ------------------------------------------------
			System.out.println("\n7. set(index,element)");

			System.out.println(ll.set(2, "Hibernate"));

			System.out.println(ll);

			// ------------------------------------------------
			// remove()
			// Purpose : Removes first element
			// Return  : Removed element
			// ------------------------------------------------
			System.out.println("\n8. remove()");

			System.out.println(ll.remove());

			System.out.println(ll);

			// ------------------------------------------------
			// remove(index)
			// Purpose : Removes using index
			// Return  : Removed element
			// ------------------------------------------------
			System.out.println("\n9. remove(index)");

			System.out.println(ll.remove(1));

			System.out.println(ll);

			// ------------------------------------------------
			// remove(object)
			// Purpose : Removes specific object
			// Return  : boolean
			// ------------------------------------------------
			System.out.println("\n10. remove(object)");

			System.out.println(ll.remove("Angular"));

			System.out.println(ll);

			// ------------------------------------------------
			// removeFirst()
			// Purpose : Removes first element
			// Return  : Removed element
			// ------------------------------------------------
			System.out.println("\n11. removeFirst()");

			System.out.println(ll.removeFirst());

			System.out.println(ll);

			// ------------------------------------------------
			// removeLast()
			// Purpose : Removes last element
			// Return  : Removed element
			// ------------------------------------------------
			System.out.println("\n12. removeLast()");

			System.out.println(ll.removeLast());

			System.out.println(ll);

			// ------------------------------------------------
			// add()
			// Adding duplicates and null
			// ------------------------------------------------
			System.out.println("\n13. Adding duplicates and null");

			ll.add("Java");
			ll.add("Java");
			ll.add(null);

			System.out.println(ll);

			// ------------------------------------------------
			// contains(object)
			// Purpose : Checks object exists or not
			// Return  : boolean
			// ------------------------------------------------
			System.out.println("\n14. contains(object)");

			System.out.println(ll.contains("Java"));
			System.out.println(ll.contains("AWS"));

			// ------------------------------------------------
			// indexOf(object)
			// Purpose : First occurrence index
			// Return  : int
			// ------------------------------------------------
			System.out.println("\n15. indexOf(object)");

			System.out.println(ll.indexOf("Java"));

			// ------------------------------------------------
			// lastIndexOf(object)
			// Purpose : Last occurrence index
			// Return  : int
			// ------------------------------------------------
			System.out.println("\n16. lastIndexOf(object)");

			System.out.println(ll.lastIndexOf("Java"));

			// ------------------------------------------------
			// size()
			// Purpose : Total elements count
			// Return  : int
			// ------------------------------------------------
			System.out.println("\n17. size()");

			System.out.println(ll.size());

			// ------------------------------------------------
			// isEmpty()
			// Purpose : Checks empty or not
			// Return  : boolean
			// ------------------------------------------------
			System.out.println("\n18. isEmpty()");

			System.out.println(ll.isEmpty());

			// ------------------------------------------------
			// subList(from,to)
			// Purpose : Creates sub list
			// Return  : List
			// ------------------------------------------------
			System.out.println("\n19. subList(from,to)");

			System.out.println(ll.subList(0, 2));

			// ------------------------------------------------
			// iterator()
			// Purpose : Forward traversal
			// Return  : Iterator
			// ------------------------------------------------
			System.out.println("\n20. iterator()");

			Iterator<String> itr = ll.iterator();

			while (itr.hasNext()) {
				System.out.println(itr.next());
			}

			// ------------------------------------------------
			// listIterator()
			// Purpose : Forward + Backward traversal
			// Return  : ListIterator
			// ------------------------------------------------
			System.out.println("\n21. listIterator()");

			ListIterator<String> litr = ll.listIterator();

			System.out.println("Forward Direction");

			while (litr.hasNext()) {
				System.out.println(litr.next());
			}

			System.out.println("Backward Direction");

			while (litr.hasPrevious()) {
				System.out.println(litr.previous());
			}

			// ------------------------------------------------
			// offer(E e)
			// Purpose : Adds element like queue
			// Return  : boolean
			// ------------------------------------------------
			System.out.println("\n22. offer(E e)");

			System.out.println(ll.offer("Microservices"));

			System.out.println(ll);

			// ------------------------------------------------
			// peek()
			// Purpose : Gets first element
			// Return  : Element
			// ------------------------------------------------
			System.out.println("\n23. peek()");

			System.out.println(ll.peek());

			// ------------------------------------------------
			// poll()
			// Purpose : Removes first element
			// Return  : Removed element
			// ------------------------------------------------
			System.out.println("\n24. poll()");

			System.out.println(ll.poll());

			System.out.println(ll);

			// ------------------------------------------------
			// push(E e)
			// Purpose : Pushes element like stack
			// Return  : void
			// ------------------------------------------------
			System.out.println("\n25. push(E e)");

			ll.push("AWS");

			System.out.println(ll);

			// ------------------------------------------------
			// pop()
			// Purpose : Removes top stack element
			// Return  : Removed element
			// ------------------------------------------------
			System.out.println("\n26. pop()");

			System.out.println(ll.pop());

			System.out.println(ll);

			// ------------------------------------------------
			// clear()
			// Purpose : Removes all elements
			// Return  : void
			// ------------------------------------------------
			System.out.println("\n27. clear()");

			ll.clear();

			System.out.println(ll);

			// ------------------------------------------------
			// isEmpty()
			// Purpose : Checks empty or not
			// Return  : boolean
			// ------------------------------------------------
			System.out.println("\n28. isEmpty() after clear");

			System.out.println(ll.isEmpty());

			System.out.println("\n========== END ==========");
		}
	
}
