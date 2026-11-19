package com.mutithreading;

public class TestThreadDemo4 extends Thread {

	public static void main(String[] args) {
		System.out.println("main method started");
		TestThreadDemo4 t1=new TestThreadDemo4();
		t1.start();
		
		TestThreadDemo4.currentThread().setName("pandu");
	    System.out.println(TestThreadDemo4.currentThread());
		System.out.println("Name : " + TestThreadDemo4.currentThread().getName());
		
		System.out.println("main method ended");

	}
	@Override
	public void run() {
		//System.out.println(Thread.currentThread());//Thread-0
		Thread.currentThread().setName("honey");
		System.out.println(Thread.currentThread());
		System.out.println("Name : " + Thread.currentThread().getName());
	}

}
