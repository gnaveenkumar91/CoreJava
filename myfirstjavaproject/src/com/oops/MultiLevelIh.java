package com.oops;
class Parent1 {
	int i=10;
	void hello() {
		System.out.println("hello method ");
	}
}
class Child1 extends Parent1{
	int j=20;
	void hello1() {
		System.out.println("hello1 called");
	}
}
class GrandChild extends Child1{
	int k=30;
	void hello2() {
		System.out.println("hello2 called");
	}
}

public class MultiLevelIh {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		GrandChild c1=new GrandChild();
		System.out.println(c1.i);
		System.out.println(c1.j);
		System.out.println(c1.k);
		c1.hello();
		c1.hello1();
		c1.hello2();

	}

}

