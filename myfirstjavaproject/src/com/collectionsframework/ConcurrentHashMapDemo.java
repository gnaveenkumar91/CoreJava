package com.collectionsframework;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {

	public static void main(String[] args) {

		// =========================================
		// Creating ConcurrentHashMap
		// =========================================
		Map<Integer,String> map =
				new ConcurrentHashMap<>();



		// =========================================
		// put()
		// =========================================
		System.out.println("--------- put() ---------");

		map.put(1, "Java");

		map.put(2, "Spring");

		map.put(3, "Hibernate");

		System.out.println(map);



		// =========================================
		// get()
		// =========================================
		System.out.println("--------- get() ---------");

		System.out.println(map.get(1));



		// =========================================
		// containsKey()
		// =========================================
		System.out.println("--------- containsKey() ---------");

		System.out.println(
				map.containsKey(2)
		);



		// =========================================
		// containsValue()
		// =========================================
		System.out.println("--------- containsValue() ---------");

		System.out.println(
				map.containsValue("Spring")
		);



		// =========================================
		// keySet()
		// =========================================
		System.out.println("--------- keySet() ---------");

		System.out.println(map.keySet());



		// =========================================
		// values()
		// =========================================
		System.out.println("--------- values() ---------");

		System.out.println(map.values());



		// =========================================
		// entrySet()
		// =========================================
		System.out.println("--------- entrySet() ---------");

		System.out.println(map.entrySet());



		// =========================================
		// putIfAbsent()
		// =========================================
		System.out.println("--------- putIfAbsent() ---------");

		System.out.println(
				map.putIfAbsent(2, "Python")
		);

		System.out.println(map);



		// =========================================
		// replace()
		// =========================================
		System.out.println("--------- replace() ---------");

		System.out.println(
				map.replace(1, "React")
		);

		System.out.println(map);



		// =========================================
		// remove()
		// =========================================
		System.out.println("--------- remove() ---------");

		System.out.println(map.remove(3));

		System.out.println(map);



		// =========================================
		// size()
		// =========================================
		System.out.println("--------- size() ---------");

		System.out.println(map.size());



		// =========================================
		// clear()
		// =========================================
		System.out.println("--------- clear() ---------");

		map.clear();

		System.out.println(map);

	}

}