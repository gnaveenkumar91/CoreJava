package com.oops.abstration;

public  abstract class TestAbs implements TestIN1  {
	//instance data
	int orgId=44;
	String name="hello";
	//constuctors
	TestAbs(){
		System.out.println("Tset  constucor abs called");
	}
	//instance methods
	void welcome() {
		System.out.println("welcome to abs class ");
	}
	//abstarct
	abstract void hello();
	
	
    //override methods from interface
	@Override
	public void method1() {
		
	}

	@Override
	public void method2() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void method3() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void method4() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void method5() {
		// TODO Auto-generated method stub
		
	}

}
