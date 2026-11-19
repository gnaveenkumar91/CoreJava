package com.collectionsframework;

import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapDemo {

	public static void main(String[] args) {

		// =========================================
		// Creating NavigableMap
		// =========================================
		NavigableMap<Integer,String> nm =
				new TreeMap<>();



		// =========================================
		// put()
		// Return Type : V
		// Purpose : Adds key-value pair
		// =========================================
		System.out.println("--------- put() ---------");

		nm.put(10, "Java");

		nm.put(20, "Spring");

		nm.put(30, "Hibernate");

		nm.put(40, "React");

		nm.put(50, "Angular");

		System.out.println(nm);



		// =========================================
		// lowerKey(K key)
		// Return Type : K
		// Purpose : Returns greatest key
		// less than given key
		// =========================================
		System.out.println("--------- lowerKey() ---------");

		System.out.println(
				nm.lowerKey(30)
		);



		// =========================================
		// higherKey(K key)
		// Return Type : K
		// Purpose : Returns smallest key
		// greater than given key
		// =========================================
		System.out.println("--------- higherKey() ---------");

		System.out.println(
				nm.higherKey(30)
		);



		// =========================================
		// floorKey(K key)
		// Return Type : K
		// Purpose : Returns greatest key
		// less than or equal to key
		// =========================================
		System.out.println("--------- floorKey() ---------");

		System.out.println(
				nm.floorKey(35)
		);



		// =========================================
		// ceilingKey(K key)
		// Return Type : K
		// Purpose : Returns smallest key
		// greater than or equal to key
		// =========================================
		System.out.println("--------- ceilingKey() ---------");

		System.out.println(
				nm.ceilingKey(35)
		);



		// =========================================
		// firstKey()
		// Return Type : K
		// Purpose : Returns first key
		// =========================================
		System.out.println("--------- firstKey() ---------");

		System.out.println(nm.firstKey());



		// =========================================
		// lastKey()
		// Return Type : K
		// Purpose : Returns last key
		// =========================================
		System.out.println("--------- lastKey() ---------");

		System.out.println(nm.lastKey());



		// =========================================
		// pollFirstEntry()
		// Return Type : Entry<K,V>
		// Purpose : Removes first entry
		// =========================================
		System.out.println("--------- pollFirstEntry() ---------");

		System.out.println(
				nm.pollFirstEntry()
		);

		System.out.println(nm);



		// =========================================
		// pollLastEntry()
		// Return Type : Entry<K,V>
		// Purpose : Removes last entry
		// =========================================
		System.out.println("--------- pollLastEntry() ---------");

		System.out.println(
				nm.pollLastEntry()
		);

		System.out.println(nm);



		// =========================================
		// descendingMap()
		// Return Type : NavigableMap<K,V>
		// Purpose : Reverse order map
		// =========================================
		System.out.println("--------- descendingMap() ---------");

		System.out.println(
				nm.descendingMap()
		);



		// =========================================
		// headMap(K toKey,boolean inclusive)
		// Return Type : NavigableMap<K,V>
		// Purpose : Returns keys before value
		// =========================================
		System.out.println("--------- headMap() ---------");

		System.out.println(
				nm.headMap(40, true)
		);



		// =========================================
		// tailMap(K fromKey,boolean inclusive)
		// Return Type : NavigableMap<K,V>
		// Purpose : Returns keys after value
		// =========================================
		System.out.println("--------- tailMap() ---------");

		System.out.println(
				nm.tailMap(20, true)
		);



		// =========================================
		// subMap(fromKey,boolean,toKey,boolean)
		// Return Type : NavigableMap<K,V>
		// Purpose : Returns range
		// =========================================
		System.out.println("--------- subMap() ---------");

		System.out.println(
				nm.subMap(20, true, 40, false)
		);



		// =========================================
		// containsKey()
		// Return Type : boolean
		// Purpose : Checks key exists or not
		// =========================================
		System.out.println("--------- containsKey() ---------");

		System.out.println(
				nm.containsKey(20)
		);



		// =========================================
		// containsValue()
		// Return Type : boolean
		// Purpose : Checks value exists or not
		// =========================================
		System.out.println("--------- containsValue() ---------");

		System.out.println(
				nm.containsValue("Spring")
		);



		// =========================================
		// get()
		// Return Type : V
		// Purpose : Returns value using key
		// =========================================
		System.out.println("--------- get() ---------");

		System.out.println(nm.get(20));



		// =========================================
		// keySet()
		// Return Type : Set<K>
		// Purpose : Returns all keys
		// =========================================
		System.out.println("--------- keySet() ---------");

		System.out.println(nm.keySet());



		// =========================================
		// values()
		// Return Type : Collection<V>
		// Purpose : Returns all values
		// =========================================
		System.out.println("--------- values() ---------");

		System.out.println(nm.values());



		// =========================================
		// entrySet()
		// Return Type : Set<Entry<K,V>>
		// Purpose : Returns entries
		// =========================================
		System.out.println("--------- entrySet() ---------");

		System.out.println(nm.entrySet());



		// =========================================
		// size()
		// Return Type : int
		// Purpose : Returns size
		// =========================================
		System.out.println("--------- size() ---------");

		System.out.println(nm.size());



		// =========================================
		// clear()
		// Return Type : void
		// Purpose : Removes all entries
		// =========================================
		System.out.println("--------- clear() ---------");

		nm.clear();

		System.out.println(nm);

	}

}
