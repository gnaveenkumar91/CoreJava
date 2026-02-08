package com.java8features.stream;

import java.util.Optional;

public class TestOptionalDemo1 {

	public static void main(String[] args) {
	
   	 Optional<String> o1=Optional.ofNullable("Srikanth");
	 Optional<String> o2=Optional.ofNullable(null);
	 
	 System.out.println(o1);
	 System.out.println(o2);
	 System.out.println(o1.isEmpty());
	 System.out.println(o1.isPresent());
	 
	 System.out.println(o2.isEmpty());
	 System.out.println(o2.isPresent());
	System.out.println("*********************************");
     String[] names= {"naveen","ramesh","raju","kiran","swathi","sandhya",null,null};
     for(String name:names) {
    	 Optional<String> o=Optional.ofNullable(name);
    	 if(o.isPresent()) {
    	 System.out.println(name.toUpperCase());
    	 } 
     }
	}

}
