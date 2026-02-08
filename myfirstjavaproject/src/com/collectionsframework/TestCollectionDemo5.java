package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo5 {

	public static void main(String[] args) {
		System.out.println("main methodd started");

		Collection<String> fruits = new ArrayList<>();
		fruits.add("Mango");
		fruits.add("Orange");
		fruits.add("Banana");
		fruits.add("Apple");

		Collection<String> veggies = new ArrayList<>();

		veggies.add("Tomato");
		veggies.add("Banana");
		veggies.add("potato");
		veggies.add("Brinjal");

		fruits.retainAll(veggies);

		System.out.println(fruits);
		
		System.out.println(veggies);
		
		

	}

}
