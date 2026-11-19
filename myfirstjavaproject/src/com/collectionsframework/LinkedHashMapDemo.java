package com.collectionsframework;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class LinkedHashMapDemo {

	public static void main(String[] args) {

		// =========================================
		// Creating LinkedHashMap
		// =========================================
		Map<Integer,String> map =
				new LinkedHashMap<>();



		// =========================================
		// put()
		// Return Type : V
		// Purpose : Adds key-value pair
		// =========================================
		System.out.println("--------- put() ---------");

		System.out.println(
				map.put(101, "Java")
		);

		System.out.println(
				map.put(102, "Spring")
		);

		System.out.println(
				map.put(103, "Hibernate")
		);

		System.out.println(map);



		// =========================================
		// putIfAbsent()
		// Return Type : V
		// Purpose : Adds only if absent
		// =========================================
		System.out.println("--------- putIfAbsent() ---------");

		System.out.println(
				map.putIfAbsent(102, "React")
		);

		System.out.println(
				map.putIfAbsent(104, "Angular")
		);

		System.out.println(map);



		// =========================================
		// get()
		// Return Type : V
		// Purpose : Returns value using key
		// =========================================
		System.out.println("--------- get() ---------");

		System.out.println(
				map.get(101)
		);



		// =========================================
		// containsKey()
		// Return Type : boolean
		// Purpose : Checks key exists or not
		// =========================================
		System.out.println("--------- containsKey() ---------");

		System.out.println(
				map.containsKey(102)
		);



		// =========================================
		// containsValue()
		// Return Type : boolean
		// Purpose : Checks value exists or not
		// =========================================
		System.out.println("--------- containsValue() ---------");

		System.out.println(
				map.containsValue("Java")
		);



		// =========================================
		// keySet()
		// Return Type : Set<K>
		// Purpose : Returns all keys
		// =========================================
		System.out.println("--------- keySet() ---------");

		Set<Integer> keys =
				map.keySet();

		System.out.println(keys);



		// =========================================
		// values()
		// Return Type : Collection<V>
		// Purpose : Returns all values
		// =========================================
		System.out.println("--------- values() ---------");

		Collection<String> values =
				map.values();

		System.out.println(values);



		// =========================================
		// entrySet()
		// Return Type : Set<Entry<K,V>>
		// Purpose : Returns entries
		// =========================================
		System.out.println("--------- entrySet() ---------");

		System.out.println(
				map.entrySet()
		);



		// =========================================
		// replace()
		// Return Type : V
		// Purpose : Replaces value
		// =========================================
		System.out.println("--------- replace() ---------");

		System.out.println(
				map.replace(101, "Python")
		);

		System.out.println(map);



		// =========================================
		// remove()
		// Return Type : V
		// Purpose : Removes entry
		// =========================================
		System.out.println("--------- remove() ---------");

		System.out.println(
				map.remove(103)
		);

		System.out.println(map);



		// =========================================
		// size()
		// Return Type : int
		// Purpose : Returns size
		// =========================================
		System.out.println("--------- size() ---------");

		System.out.println(
				map.size()
		);



		// =========================================
		// isEmpty()
		// Return Type : boolean
		// Purpose : Checks map empty or not
		// =========================================
		System.out.println("--------- isEmpty() ---------");

		System.out.println(
				map.isEmpty()
		);



		// =========================================
		// clear()
		// Return Type : void
		// Purpose : Removes all entries
		// =========================================
		System.out.println("--------- clear() ---------");

		map.clear();

		System.out.println(map);

	}

}
