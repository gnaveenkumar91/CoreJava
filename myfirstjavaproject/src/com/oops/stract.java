package com.oops;

abstract class Test2 {
	void method1() {
		System.out.println("method1 called");
	}

	abstract void method2();
}

public  class stract extends Test1 {

	public static void main(String[] args) {
		System.out.println("hello abstract");
	}
   // @Override
	void method2() {
		System.out.println("method2 called");
	}
	

}
abstract class Normal extends stract{
//	@Override
//	void method2() {
//		System.out.println("method2 called");
//	}
	abstract void method2();
	
}