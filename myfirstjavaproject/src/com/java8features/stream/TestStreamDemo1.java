package com.java8features.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestStreamDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started");
		List<Integer> l = new ArrayList<>();
		l.add(10);
		l.add(80);
		l.add(17);
		l.add(10);
		l.add(11);
		l.add(13);
		l.add(18);
		l.add(19);
		l.add(3);
		l.add(60);
		l.add(83);
		l.add(43);
		l.add(23);
		l.add(27);
		l.add(26);
		l.add(90);
		l.add(97);
		l.add(33);
		l.add(32);
		l.add(67);

		Stream<Integer> s = l.stream();

		List<Integer> l1 = s.filter(i -> i % 2 == 0)
				           .collect(Collectors.toList());
		System.out.println(l1);

	}

}
