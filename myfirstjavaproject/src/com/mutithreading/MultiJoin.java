package com.mutithreading;

class Thread1 extends Thread {

	@Override
	public void run() {
		int sum = 0;
		for (int i = 0; i <= 10; i++) {
			System.out.println("Thread1  : " + i);
			sum = sum + i;
		}
		System.out.println("sum of thread1  : " + sum);

	}

}

class Thread2 extends Thread {
	
	Thread3 t3;

	 Thread2(Thread3 t3) {
		this.t3=t3;//shared same object thread 2 and thread3
	}

	@Override
	public void run() {
		int sum = 0;
		for (int i = 11; i <= 19; i++) {
			if (i == 15) {
				try {
					t3.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			System.out.println("Thread2  : " + i);
			sum = sum + i;
		}
		System.out.println("sum of thread2  : " + sum);

	}

}

class Thread3 extends Thread {

	@Override
	public void run() {
		int sum = 0;
		for (int i = 20; i <= 30; i++) {
			System.out.println("Thread3  : " + i);
			sum = sum + i;
		}
		System.out.println("sum of thread3 : " + sum);

	}

}

public class MultiJoin {

	public static void main(String[] args) {

		System.out.println("main method started");
		Thread1 t1=new Thread1();
		Thread3 t3=new Thread3();
		Thread2 t2=new Thread2(t3);
		
		t1.start();
		t3.start();
		t2.start();

	}

}
