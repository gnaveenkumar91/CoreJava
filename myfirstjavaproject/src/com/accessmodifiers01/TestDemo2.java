package com.accessmodifiers01;

public class TestDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started from testdemo2");
		TestDemo1 t1=new TestDemo1();
		//access the private data outside of the class is not possible
		//TestDemo1 t1=new TestDemo1();
//		System.out.println(t1.id1);
//		System.out.println(t1.name1);
//		t1.method1();
		
//access the <default> data outside of the class or within the package is  possible
		
		System.out.println(t1.id2);
		System.out.println(t1.name2);
		t1.method2();
		//access the public data outside the class or within package is possible
		System.out.println(t1.id3);
		System.out.println(t1.name3);
		t1.method3();
		//access the protected data within the package
		System.out.println(t1.id4);
		System.out.println(t1.name4);
		t1.method4();

	}

}
