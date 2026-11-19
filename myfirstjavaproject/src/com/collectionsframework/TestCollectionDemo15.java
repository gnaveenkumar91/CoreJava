package com.collectionsframework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestCollectionDemo15 {

	public static void main(String[] args) {
		List<Integer> l = new ArrayList<>();
		l.add(100);
		l.add(101);
		l.add(102);
		l.add(103);
		l.add(102);
		l.add(105);
		l.add(101);
//		for(int i=0;i<l.size();i++) {  // java.lang.OutOfMemoryError
//			System.out.println(l.get(i));
//			l.add(3);
//		}

		System.out.println("*************failfast*******************");

		for (int a : l) {
			// l.add(100);//java.util.ConcurrentModificationException
			System.out.println(a);
			// l.add(100);//java.util.ConcurrentModificationException
		}
		Iterator<Integer> l1 = l.iterator();
		while (l1.hasNext()) {
         //		l.add(109); //java.util.ConcurrentModificationException
			System.out.println(l1.next());
			//l.add(109);
		}
		
		

		System.out.println("*************failSafe**************");
		List<Integer> list = new CopyOnWriteArrayList<>();
		list.add(111);
		list.add(112);
		list.add(113);
		list.add(114);
		list.add(115);
		
		for(int list1:list) {
			list.add(222);
			System.out.println(list1);
			//list.add(222);
			
		}
		System.out.println(list);
//		Iterator<Integer> list2=list.iterator();
//		while(list2.hasNext()) {
//			System.out.println(list2.next());
//		}

	}

}
