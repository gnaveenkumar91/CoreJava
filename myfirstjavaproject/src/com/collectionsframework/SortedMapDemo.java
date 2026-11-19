package com.collectionsframework;

import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapDemo {

	public static void main(String[] args) {

		// =========================================
		// Creating SortedMap
		// =========================================
		SortedMap<Integer,String> sm =
				new TreeMap<>();



		// =========================================
		// put()
		// Return Type : V
		// Purpose : Adds key-value pair
		// =========================================
		System.out.println("--------- put() ---------");

		sm.put(101, "Java");

		sm.put(105, "Spring");

		sm.put(107, "Hibernate");

		sm.put(102, "React");

		sm.put(104, "Angular");

		System.out.println(sm);



		// =========================================
		// firstKey()
		// Return Type : K
		// Purpose : Returns first key
		// =========================================
		System.out.println("--------- firstKey() ---------");

		System.out.println(sm.firstKey());



		// =========================================
		// lastKey()
		// Return Type : K
		// Purpose : Returns last key
		// =========================================
		System.out.println("--------- lastKey() ---------");

		System.out.println(sm.lastKey());



		// =========================================
		// headMap(K toKey)
		// Return Type : SortedMap<K,V>
		// Purpose : Returns keys less than toKey
		// =========================================
		System.out.println("--------- headMap() ---------");

		System.out.println(
				sm.headMap(104)
		);



		// =========================================
		// tailMap(K fromKey)
		// Return Type : SortedMap<K,V>
		// Purpose : Returns keys greater than
		// or equal to fromKey
		// =========================================
		System.out.println("--------- tailMap() ---------");

		System.out.println(
				sm.tailMap(103)
		);



		// =========================================
		// subMap(K fromKey,K toKey)
		// Return Type : SortedMap<K,V>
		// Purpose : Returns keys between range
		// =========================================
		System.out.println("--------- subMap() ---------");

		System.out.println(
				sm.subMap(102, 105)
		);



		// =========================================
		// keySet()
		// Return Type : Set<K>
		// Purpose : Returns all keys
		// =========================================
		System.out.println("--------- keySet() ---------");

		System.out.println(sm.keySet());



		// =========================================
		// values()
		// Return Type : Collection<V>
		// Purpose : Returns all values
		// =========================================
		System.out.println("--------- values() ---------");

		System.out.println(sm.values());



		// =========================================
		// entrySet()
		// Return Type : Set<Entry<K,V>>
		// Purpose : Returns entries
		// =========================================
		System.out.println("--------- entrySet() ---------");

		System.out.println(sm.entrySet());



		// =========================================
		// containsKey()
		// Return Type : boolean
		// Purpose : Checks key exists or not
		// =========================================
		System.out.println("--------- containsKey() ---------");

		System.out.println(
				sm.containsKey(103)
		);



		// =========================================
		// containsValue()
		// Return Type : boolean
		// Purpose : Checks value exists or not
		// =========================================
		System.out.println("--------- containsValue() ---------");

		System.out.println(
				sm.containsValue("React")
		);



		// =========================================
		// get()
		// Return Type : V
		// Purpose : Returns value using key
		// =========================================
		System.out.println("--------- get() ---------");

		System.out.println(sm.get(101));



		// =========================================
		// remove()
		// Return Type : V
		// Purpose : Removes entry
		// =========================================
		System.out.println("--------- remove() ---------");

		System.out.println(sm.remove(105));

		System.out.println(sm);



		// =========================================
		// size()
		// Return Type : int
		// Purpose : Returns size
		// =========================================
		System.out.println("--------- size() ---------");

		System.out.println(sm.size());



		// =========================================
		// clear()
		// Return Type : void
		// Purpose : Removes all entries
		// =========================================
		System.out.println("--------- clear() ---------");

		sm.clear();

		System.out.println(sm);

	}

}
