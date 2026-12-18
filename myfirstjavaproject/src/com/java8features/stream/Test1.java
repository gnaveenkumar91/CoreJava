package com.java8features.stream;

import java.util.Arrays;
import java.util.List;

//without stream api
public class Test1 {

	public static void main(String[] args) {
	     List<Integer> numbers =
	             Arrays.asList(10, 15, 20, 25, 30);

	         for (int n : numbers) {
	             if (n % 2 == 0) {
	                 System.out.println(n);
	             }
	         }
	}

}
