package com.java8features;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestDemo8 {

	public static void main(String[] args) {
		System.out.println("main method started");
		List<Integer> l=Arrays.asList(10, 5, 89, 76, 3, 43, 87, 1, 8);
//		Comparator<Integer> c=new Comparator<Integer>() {
//
//			@Override
//			public int compare(Integer l1, Integer l2) {
//				
//				if(l1 > l2)
//		            return 1;
//
//		        else if(l1 < l2)
//		            return -1;
//
//		        else
//		            return 0;
//		    }
//		   
//			
//		};
		Comparator<Integer> c = (l1, l2) -> (l1 > l2) ? 1 : (l1 < l2) ? -1 : 0;
		Collections.sort(l, c);
		System.out.println(l);
		

	}

}
