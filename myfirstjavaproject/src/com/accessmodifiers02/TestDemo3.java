package com.accessmodifiers02;

import com.accessmodifiers01.TestDemo1;

public class TestDemo3 extends TestDemo1{

	public static void main(String[] args) {
		System.out.println("main method from testdemo3");
		TestDemo1 t1=new TestDemo1();
		TestDemo3 t=new TestDemo3();
		
//access the protected data outside of tha package is  possible when subclass reference only
				System.out.println(t.id4);
				System.out.println(t.name4);
				t.method4();
//access th <default> data outside of the package is not possible
//		System.out.println(t1.id2);
//		System.out.println(t1.name2);
//		t1.method2();
		
//access the public data outside of the packages
		System.out.println(t1.id3);
		System.out.println(t1.name3);
		t1.method3();
//access the protected data outside of tha package is not possible
//		System.out.println(t1.id4);
//		System.out.println(t1.name4);
//		t1.method4();

	}

}
