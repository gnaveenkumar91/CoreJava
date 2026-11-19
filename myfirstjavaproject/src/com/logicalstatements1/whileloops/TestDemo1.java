package com.logicalstatements1.whileloops;

public class TestDemo1 {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("main method started");
		int n = 10;
		while (n > 5) {
			System.out.println("hello");
			Thread.sleep(1000);
			n--;
		}
	}

}
