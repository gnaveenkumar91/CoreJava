package com.oops.abstration;

public interface TestIN1 {
	 public void method1();

	public void method2();

	public void method3();

	public void method4();

	public void method5();

	default void method6() {
		System.out.println("method6");

	}

	static void method7() {
		System.out.println("method7");

	}

	private void method8() {
		System.out.println("method8");

	}
}
