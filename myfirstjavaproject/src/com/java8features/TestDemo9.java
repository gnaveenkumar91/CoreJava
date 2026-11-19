package com.java8features;
import java.util.function.Predicate;

//@FunctionalInterface
//interface Predicate<T>{ //this is userinterface not getting capabilites from java.util.function
//	boolean test(T t);
//}


//class MyTest implements Predicate<Integer> { // this is predefined getting capabilites from import
//												// java.util.function.Predicate directly
//
//	@Override
//	public boolean test(Integer x) {
//		return x > 10;
//	}
//
//}



public class TestDemo9 {

	public static void main(String[] args) {
		System.out.println("main method started");
		

//		Predicate<Integer> p= new MyTest();
//		System.out.println(p.test(20));
		Predicate<Integer> n = x -> x > 10;
		System.out.println(n.test(30));
		
		

	}

}
