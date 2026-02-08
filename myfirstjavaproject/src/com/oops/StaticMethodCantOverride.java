package com.oops;

import java.io.IOException;

//method hiding
class Test1 {
	int a=10;
	static String name="naveen";
	//static final int b=100;
	static int b=100;
	public static void main(String[] args) {
      System.out.println("main method from Test1");
      //Test1. b=200; The final field Test1.b cannot be assigned
      Test1.b=200;
	}
}

public class StaticMethodCantOverride extends Test1 {
	void hello() {
		a=20;
		name="java";
		System.out.println(a);
		System.out.println(name);
	}
    //@Override C.E
	public static void main(String[] args)  {
		System.out.println("main method from StaticMethodCantOverride");//method hiding
		StaticMethodCantOverride s1= new StaticMethodCantOverride();
		s1.hello();   
	}

}
