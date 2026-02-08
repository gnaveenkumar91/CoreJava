package com.oops;

//implicit single inheritence
public class TestInDemo1 implements Cloneable {
        int i1=10;
        String name1="nani";
	public static void main(String[] args) throws CloneNotSupportedException  {
		System.out.println("main method started");
		TestInDemo1 t1 = new TestInDemo1();
		System.out.println(t1);
		System.out.println(t1.hashCode());
		System.out.println(t1.i1);
		System.out.println(t1.name1);

		int a1 = 0x27716f4;
		System.out.println(a1);

		Object t2=t1.clone();
		System.out.println(t2);
		

	}

}
