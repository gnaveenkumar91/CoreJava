package com.stringhandling;

public final class TestStrDemo5 {
	private final int a;

	public int getA() {
		return a;
	}

	TestStrDemo5(int a) {
		this.a = a;
		//System.out.println(a);
	}

	public static void main(String[] args) {
		TestStrDemo5 t = new TestStrDemo5(7);
		System.out.println(t.getA());
		

	}

}
