package com.java8features.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Test2 {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10, 23, 45, 67, 30);
		list.stream()
		.filter(n -> n % 2 == 0)
		.forEach(System.out::println);
		System.out.println("---------------------");
		list.stream()
		.map(s->s*2)
		.forEach(System.out::println);
		// .forEach(n->System.out.println(n));
		System.out.println("----------------------------");
		List<Integer> emp = Arrays.asList(6000, 900, 800000, 2000);
		emp.stream()
		.filter(n -> n > 3000)
		.forEach(System.out::println);

		System.out.println("---------------------------");
		
		List<String> names =
			    Arrays.asList("naveen", "rahul", "kiran");

			names.stream()
			     .map(name -> name.toUpperCase())
			     .forEach(System.out::println);
			
	System.out.println("sorted");
	List<Integer> nums =
		    Arrays.asList(50, 10, 40, 20, 30,10);

		nums.stream()
		    .sorted()
		    .forEach(System.out::println);
		System.out.println("********************8");
		nums.stream()
	    .sorted(Comparator.reverseOrder())
	    .forEach(System.out::println);
		
		System.out.println("distinct");
			nums.stream()
			    .distinct()
			    .forEach(System.out::println);
			
			System.out.println("limit");
			nums.stream()
		    .limit(3)
		    .forEach(System.out::println);
			
			System.out.println("skip");
			nums.stream()
		    .skip(2)
		    .forEach(System.out::println);
	}

}
