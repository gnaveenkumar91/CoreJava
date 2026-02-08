package com.oops.abstration;

public class TestAbsDemo {

	public static void main(String[] args) {
		
//		  interface TestIn3{
//		  
//		  }
		 
		TestIN1 i1=new TestA();
		i1.method1();
		i1.method2();
		i1.method3();
		i1.method4();
		TestAbs i2=new TestA();
		i2.welcome();
		System.out.println(i2.orgId);
//		cannot instantiate the type TestAbs
//		TestAbs a=new TestAbs();
	}

}
