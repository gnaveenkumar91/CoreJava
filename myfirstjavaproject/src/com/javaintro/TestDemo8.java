package com.javaintro;

public class TestDemo8 {

	public static void main(String[] args) {
		System.out.println("main method started");
		//8@79fc0f2f
		TestDemo8 t=new TestDemo8();
		
		//8@50040f0c
		TestDemo8 t1=new TestDemo8();
		
		//8@2dda6444
		TestDemo8 t2=new TestDemo8();
		//
		TestDemo8 t3=new TestDemo8();
	    t3=t2;
		t=null;
		System.gc();
		System.out.println(t);//adrees of the object, TestDemo8@27716f4
		
		System.out.println(t1);//TestDemo8@8efb846
		System.out.println(t2);// TestDemo8@2a84aee7
		System.out.println(t3);//TestDemo8@a09ee92
		System.out.println("main method ended!");

	}

}
