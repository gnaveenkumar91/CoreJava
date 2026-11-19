package com.stringhandling;

public class TestStrDemo22 {
	static void main(String[] args) {
		add(10);
		add(10, 20);
		add(10, 20, 30);
		add(10, 20, 30,40);
		add(10, 20, 30,40,50);

	}

	static void add(int... b) {
		int sum=0;
		for(int n:b) {
			sum=sum+n;
		}
		System.out.println("Sum : " +sum);
	}
	
	
}
