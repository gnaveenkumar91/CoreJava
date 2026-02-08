package com.oops;
class Parent2 {
	int i=10;
	void hello() {
		System.out.println("hello method ");
	}
}
class Child2 extends Parent2{
	int j=20;
	void hello1() {
		System.out.println("hello1 called");
	}
}
class Child3 extends Parent2{
	int j=20;
	void hello1() {
		System.out.println("hello1 called");
	}
}
class GrandChild2 extends Child3{
	int k=30;
	void hello2() {
		System.out.println("hello2 called");
	}
}
class GrandChild3 extends Child3{
	int k=30;
	void hello2() {
		System.out.println("hello2 called");
	}
}

public class HirarchialIh {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
