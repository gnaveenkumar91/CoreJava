package com.collectionsframework;

import java.util.IdentityHashMap;
import java.util.Map;

public class IdentityHashMapDemo {

	public static void main(String[] args) {

		// =========================================
		// Creating IdentityHashMap
		// =========================================
		Map<String,String> map =
				new IdentityHashMap<>();



		// =========================================
		// put()
		// Return Type : V
		// Purpose : Adds key-value pair
		// =========================================
		System.out.println("--------- put() ---------");

		String s1 = new String("Java");

		String s2 = new String("Java");

		map.put(s1, "Spring");

		map.put(s2, "Hibernate");

		System.out.println(map);



		// =========================================
		// get()
		// Return Type : V
		// Purpose : Returns value using key
		// =========================================
		System.out.println("--------- get() ---------");

		System.out.println(map.get(s1));



		// =========================================
		// containsKey()
		// Return Type : boolean
		// Purpose : Checks key exists or not
		// =========================================
		System.out.println("--------- containsKey() ---------");

		System.out.println(
				map.containsKey(s2)
		);



		// =========================================
		// containsValue()
		// Return Type : boolean
		// Purpose : Checks value exists or not
		// =========================================
		System.out.println("--------- containsValue() ---------");

		System.out.println(
				map.containsValue("Spring")
		);



		// =========================================
		// keySet()
		// Return Type : Set<K>
		// Purpose : Returns all keys
		// =========================================
		System.out.println("--------- keySet() ---------");

		System.out.println(map.keySet());



		// =========================================
		// values()
		// Return Type : Collection<V>
		// Purpose : Returns all values
		// =========================================
		System.out.println("--------- values() ---------");

		System.out.println(map.values());



		// =========================================
		// entrySet()
		// Return Type : Set<Entry<K,V>>
		// Purpose : Returns entries
		// =========================================
		System.out.println("--------- entrySet() ---------");

		System.out.println(map.entrySet());



		// =========================================
		// remove()
		// Return Type : V
		// Purpose : Removes entry
		// =========================================
		System.out.println("--------- remove() ---------");

		System.out.println(map.remove(s1));

		System.out.println(map);



		// =========================================
		// size()
		// Return Type : int
		// Purpose : Returns size
		// =========================================
		System.out.println("--------- size() ---------");

		System.out.println(map.size());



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
