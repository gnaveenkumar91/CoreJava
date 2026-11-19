package com.java8features.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class TestDemo1 {

	public static void main(String[] args) {
      List<String>s=Arrays.asList("ramya","soumya","ramu","nikiths");
               Stream<String> str=s.stream()
            		              .filter(name->name.contains("s"))
            		              .map(name->name.toUpperCase());
            		              str.forEach(System.out::println);
            		             
      
	}

}
