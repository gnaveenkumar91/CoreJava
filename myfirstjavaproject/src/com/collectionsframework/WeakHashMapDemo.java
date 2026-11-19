package com.collectionsframework;

import java.util.Map;
import java.util.WeakHashMap;

public class WeakHashMapDemo {

	public static void main(String[] args)
			throws InterruptedException {

		// =========================================
		// Creating WeakHashMap
		// =========================================
		Map<Object,String> map =
				new WeakHashMap<>();

		Object obj = new Object();



		// =========================================
		// put()
		// =========================================
		System.out.println("--------- put() ---------");

		map.put(obj, "Java");

		System.out.println(map);



		// =========================================
		// get()
		// =========================================
		System.out.println("--------- get() ---------");

		System.out.println(map.get(obj));



		// =========================================
		// containsKey()
		// =========================================
		System.out.println("--------- containsKey() ---------");

		System.out.println(
				map.containsKey(obj)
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
		// size()
		// =========================================
		System.out.println("--------- size() ---------");

		System.out.println(map.size());



		// =========================================
		// Garbage Collection Demo
		// =========================================
		System.out.println("--------- GC Demo ---------");

		obj = null;

		System.gc();

		Thread.sleep(5000);

		System.out.println(map);



		// =========================================
		// clear()
		// =========================================
		System.out.println("--------- clear() ---------");

		map.clear();

		System.out.println(map);

	}

}
