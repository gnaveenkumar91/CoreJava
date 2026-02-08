package com.collectionsframework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TestDemoLab4 {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>(Arrays.asList(10, 22, 23, 22, 11, 12, 12, 14, 17, 1, 2) );
	Set<Integer> l=new HashSet<>(list);
	System.out.println(l);

	}

}
