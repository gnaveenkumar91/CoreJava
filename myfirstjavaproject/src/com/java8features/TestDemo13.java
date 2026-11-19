package com.java8features;

import java.time.LocalDate;
import java.util.Date;
import java.util.Random;
import java.util.function.Supplier;

//class Test13 implements Supplier<String>{
//
//	@Override
//	public String get() {
//		
//		return "naveen";
//	}
//	
//}

//class Test13 implements Supplier<Date>{
//
//	@Override
//	public Date get() {
//		
//		return new Date() ;
//	}
//	
//}

class Employee{
	int id=101;
	String name="naveen";
}
public class TestDemo13 {

	public static void main(String[] args) {
        System.out.println("main method started");
//         Supplier<String> s=new Test13();
//         System.out.println(s.get());
		
        Supplier<String> s=() ->{
        	return "naveen";
        };
        System.out.println(s.get());
        System.out.println("------------");
//        Supplier<Date> s1=new Test13();
//        System.out.println(s1.get());
         Supplier<Date> s1=()->{
        	 return new Date();
        	 
         };
         System.out.println(s1.get());
         Supplier<Integer> s2 = () -> new Random().nextInt(10);
 		System.out.println(s2.get());
 		
 		Supplier<LocalDate> s3 = () -> LocalDate.now();
        System.out.println(s3.get());
        System.out.println("=======Employee Object=============");
		Supplier<Employee> s4 = () -> {
			return new Employee();
		};
		Employee e= s4.get();
		System.out.println(e.id);
		System.out.println(e.name);
	}
}


