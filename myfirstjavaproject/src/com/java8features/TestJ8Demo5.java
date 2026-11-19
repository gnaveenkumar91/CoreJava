package com.java8features;
//multithreading

//class TestThreadDemo5 implements Runnable {
//
//	@Override
//	public void run() {
//		for (int i = 0; i <= 10; i++) {
//			System.out.println("run : " + i);
//		}
//	}
//
//}

public class TestJ8Demo5 {

	public static void main(String[] args) {
		System.out.println("main method started");

		// TestThreadDemo5 r = new TestThreadDemo5();

		Runnable r = () -> {
			for (int i = 0; i <= 10; i++) {
				System.out.println("run : " + i);
			}
		};
		Thread t1 = new Thread(r);
		t1.start();
		for (int i = 0; i <= 10; i++) {
			System.out.println("main : " + i);
		}
	}

}
