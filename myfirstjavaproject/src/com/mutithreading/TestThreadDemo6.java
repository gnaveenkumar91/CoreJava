package com.mutithreading;

class Test1 extends Thread {

	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			//Thread.yield();
			System.out.println("Child Thread");
		}
	}
}

public class TestThreadDemo6 {

	public static void main(String[] args) {

		Test1 t = new Test1();
		t.start();
		for (int i = 0; i < 10; i++) {
			Thread.yield();
			System.out.println("Main Thread");
		}
	}

}
