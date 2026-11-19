package com.java8features;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
//LambdaExpressions vs Collections related Compartor -->customizedorder
public class TestJ8Demo7 {

	public static void main(String[] args) {
		System.out.println("main method started");
		List<Integer> l = Arrays.asList(10, 5, 89, 76, 3, 43, 87, 1, 8);
		Comparator<Integer> c = (l1, l2) -> (l1 > l2) ? 1 : (l1 < l2) ? -1 : 0;
		Collections.sort(l, c);
		System.out.println(l);
	}

}
