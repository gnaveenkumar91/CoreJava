package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo4 {

	public static void main(String[] args) {
		Collection<String> cricketers= new ArrayList();
		 cricketers.add("MSD");
		 cricketers.add("Virat");
		 cricketers.add("Rohit");
		 cricketers.add("Rahul");
		 cricketers.add("Sachin");
		 cricketers.add("Gambir");
		 
		 cricketers.remove("Gambir");
		 
		 Iterator<String>itr=cricketers.iterator();
		 while(itr.hasNext()) {
			// System.out.println(itr.next());
			 if(itr.next().equals("Rahul")) {
				 itr.remove();
			 }
			 
		 }
		 System.out.println(cricketers);
		 
		 
		 System.out.println("**************");
		 for(String cricketer:cricketers) {
			 System.out.println(cricketer);
		 }

	}

}
