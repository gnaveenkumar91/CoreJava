package com.java8features;

import java.util.function.Predicate;


//class Test10 implements Predicate<String>{
//
//	@Override
//	public boolean test(String s) {
//		return s.contains("m");
//	}
	
//}

public class TestDemo10 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
//		Predicate<String>p=new Test10();
//		System.out.println(p.test("mahendra"));
		
		Predicate<String>str=(s)->s.toLowerCase().contains("k");
		
		System.out.println(str.test("Hello"));
		System.out.println(str.test("Mahendar"));
		System.out.println(str.test("Kavitha"));
		System.out.println(str.test("Kavya"));
		System.out.println(str.test("mk"));
		
		
		
		System.out.println("------------------");
		Predicate<Integer> num=(n) -> {  //When using { } block, you must write: return 
			return n%2==1;
		};
		System.out.println(num.test(89));
		
		System.out.println("**********positive num************");
		Predicate<Integer>n1=(n)-> {
			return n>0;
		};
		System.out.println(n1.test(10));
		System.out.println(n1.test(-5));
		System.out.println(n1.test(0));
		
		System.out.println("**********string lerngth************");
		Predicate<String> str1=(s)->{
			return s.length()>5; 
		};
        System.out.println(str1.test("naveen"));
        System.out.println(str1.test("nani"));
        
        System.out.println("**********string startwith************");
        Predicate<String>str2=(s)->{
        	return s.startsWith("k");
        };
        System.out.println(str2.test("Kavithamma"));
        System.out.println(str2.test("kavithamma"));

        System.out.println("**********string endstwith************");
        Predicate<String>str3=(s)->{
        	return s.endsWith("a");
        };
        System.out.println(str2.test("mAHI"));
        System.out.println(str2.test("kavithamma"));
        
        
        System.out.println("=======and or not============");
        Predicate<Integer>greater=n->n>10;
        Predicate<Integer>even =n->n%2==0;
        System.out.println(greater.and(even).test(30));
        System.out.println(greater.and(even).test(13));
        
        System.out.println(greater.or(even).test(15));
        System.out.println("-----------------------");
        Predicate<String> empty = s -> s.isEmpty();
        System.out.println(empty.negate().test(""));
        System.out.println(empty.negate().test("Java"));
  
        
	}

}
