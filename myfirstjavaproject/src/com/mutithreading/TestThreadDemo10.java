package com.mutithreading;

class Must {
	void hello() {
	        for(int i=0;i<10;i++) {
	        	System.out.println("Must class "+i);
	        }
	}
}

public class TestThreadDemo10  extends Must implements Runnable {

	public static void main(String[] args) {

		TestThreadDemo10 t1 = new TestThreadDemo10();
		//t1.hello();// runs first
		// then
//		Thread th=new Thread(t1);
//		th.start();
		new Thread(t1).start();
		for (int i = 0; i < 15; i++) {
			System.out.println("main" + i);
		}
		System.out.println("main method ended");
	}

	@Override
	public void run() {
		 hello(); // calling parent method
		for (int i = 0; i < 10; i++) {
			System.out.println("run" + i);
		}
	}

}
