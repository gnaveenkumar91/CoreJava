package com.arrays;

public class StringsArr {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		String[] names= {"naveen","klyan","nani"};
		//System.out.println(names[0]);
		//based on indexes and conditions
		for(int i=0;i<names.length;i++) {
			if(names[i].toUpperCase().contains("K")) {
				System.out.println(names[i]);
			}
//			if(names[i].toUpperCase().startsWith("N")) {
//				System.out.println(names[i]);
//			}
			//System.out.println(names[i]);
		}
		//base on collection of elements
		//for each or enhanced for loop-->from collection of elements take each element
//		for(String s:names) {//for each value from collection of elements
//			//System.out.println(s);
//			if(s.startsWith("N")) {
//				System.out.println(s);
//				
//			}
//		}

	}

}
