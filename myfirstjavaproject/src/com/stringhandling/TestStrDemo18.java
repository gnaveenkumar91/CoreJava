package com.stringhandling;

public class TestStrDemo18 {
	int id=101;
	String name="naveen"; 
	@Override
	public String toString() {
		return "Info : ID : "+ id +" Name : "+name;
	}

	public static void main(String[] args) {
		TestStrDemo18 t = new TestStrDemo18();
		System.out.println(t);
		System.out.println(t.toString());// 2a84aee7
		int a = 0x2a84aee7;
		System.out.println(a);
		System.out.println(System.identityHashCode(t));//Object class:
		System.out.println(t.hashCode()); //hashCode() == identityHashCode()
		
System.out.println("----------------------");
		String s = new String("sri");// s r i
		System.out.println(s);
		System.out.println(s.toString());
		System.out.println(s.hashCode());//String class:
		System.out.println(System.identityHashCode(s)); // hashCode() != identityHashCode()
		System.out.println("main metho ended");

	}

}
