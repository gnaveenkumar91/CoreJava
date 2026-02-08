package com.java8features.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestStreamDemo2 {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1, 20, 30, 33, 45, 67, 92, 92, 93, 64, 23, 15, 13);

		List<Integer> updatedList = list.stream()
				.filter(i -> i > 25)
				.sorted()
				.distinct()
				.collect(Collectors.toList());
		//System.out.println(updatedList);
		
		updatedList.forEach(System.out::println);
	}

}
