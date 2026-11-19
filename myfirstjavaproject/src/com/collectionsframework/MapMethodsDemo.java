package com.collectionsframework;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapMethodsDemo {

	public static void main(String[] args) {

		// =========================================
		// Creating Map Object
		// =========================================
		Map<Integer, String> map =
				new HashMap<>();



		// =========================================
		// put(K key,V value)
		// Return Type : V
		// Purpose : Adds key-value pair
		// =========================================
		System.out.println("--------- put() ---------");

		System.out.println(map.put(1, "Java"));

		System.out.println(map.put(2, "Spring"));

		System.out.println(map.put(3, "Hibernate"));

		System.out.println(map);



		// =========================================
		// putIfAbsent(K key,V value)
		// Return Type : V
		// Purpose : Adds only if key absent
		// =========================================
		System.out.println("--------- putIfAbsent() ---------");

		System.out.println(
				map.putIfAbsent(2, "React")
		);

		System.out.println(
				map.putIfAbsent(4, "Angular")
		);

		System.out.println(map);



		// =========================================
		// get(Object key)
		// Return Type : V
		// Purpose : Returns value using key
		// =========================================
		System.out.println("--------- get() ---------");

		System.out.println(map.get(1));



		// =========================================
		// getOrDefault(Object key,V defaultValue)
		// Return Type : V
		// Purpose : Returns default if key absent
		// =========================================
		System.out.println("--------- getOrDefault() ---------");

		System.out.println(
				map.getOrDefault(10, "Not Found")
		);



		// =========================================
		// containsKey(Object key)
		// Return Type : boolean
		// Purpose : Checks key exists or not
		// =========================================
		System.out.println("--------- containsKey() ---------");

		System.out.println(
				map.containsKey(2)
		);



		// =========================================
		// containsValue(Object value)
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

		Set<Integer> keys = map.keySet();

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
		// Purpose : Returns key-value pairs
		// =========================================
		System.out.println("--------- entrySet() ---------");

		System.out.println(map.entrySet());



		// =========================================
		// size()
		// Return Type : int
		// Purpose : Returns number of entries
		// =========================================
		System.out.println("--------- size() ---------");

		System.out.println(map.size());



		// =========================================
		// isEmpty()
		// Return Type : boolean
		// Purpose : Checks map empty or not
		// =========================================
		System.out.println("--------- isEmpty() ---------");

		System.out.println(map.isEmpty());



		// =========================================
		// replace(K key,V value)
		// Return Type : V
		// Purpose : Replaces value
		// =========================================
		System.out.println("--------- replace() ---------");

		System.out.println(
				map.replace(1, "Python")
		);

		System.out.println(map);



		// =========================================
		// remove(Object key)
		// Return Type : V
		// Purpose : Removes entry using key
		// =========================================
		System.out.println("--------- remove() ---------");

		System.out.println(
				map.remove(2)
		);

		System.out.println(map);



		// =========================================
		// remove(Object key,Object value)
		// Return Type : boolean
		// Purpose : Removes exact key-value pair
		// =========================================
		System.out.println("--------- remove(key,value) ---------");

		System.out.println(
				map.remove(3, "Hibernate")
		);

		System.out.println(map);



		// =========================================
		// replaceAll()
		// Return Type : void
		// Purpose : Replaces all values
		// =========================================
		System.out.println("--------- replaceAll() ---------");

		map.replaceAll(
				(k,v) -> v.toUpperCase()
		);

		System.out.println(map);



		// =========================================
		// forEach()
		// Return Type : void
		// Purpose : Traversing map
		// =========================================
		System.out.println("--------- forEach() ---------");

		map.forEach(
				(k,v) ->
				System.out.println(k+"->"+v)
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