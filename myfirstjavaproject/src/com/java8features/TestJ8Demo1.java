package com.java8features;

@FunctionalInterface
interface TestIn1{
	void hello();
}

//class TestDemo1 implements TestIn1{
//
//	@Override
//	public void hello() {
//		System.out.println("simple concept is java8 features");
//	}
	
//}

public class TestJ8Demo1 {

	public static void main(String[] args) {
		TestIn1 t= () -> System.out.println("simple concept is java8 features");
		
//		TestIn1 t= () -> {
//			System.out.println("simple concept is java8 features");
//		};
		t.hello();
	}

}
