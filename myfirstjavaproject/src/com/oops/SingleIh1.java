package com.oops;
class Parent {
	int i=10;
	void hello() {
		System.out.println("hello method ");
	}
}
class Child extends Parent{
	int j=20;
	void hello1() {
		System.out.println("hello1 called");
	}
}

public class SingleIh1 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Child c1=new Child();
		System.out.println(c1.i);
		System.out.println(c1.j);
		c1.hello();
		c1.hello1();

	}

}
