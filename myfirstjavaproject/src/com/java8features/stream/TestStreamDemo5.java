package com.java8features.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestStreamDemo5 {

	public static void main(String[] args) {
		
	List<String> sentence=Arrays.asList("hello word","java stream flatmap","java is somple");
	List<String> words=sentence.stream()
			                   .flatMap(s -> Arrays.stream(s.split(" ")))
			                   .collect(Collectors.toList());
	System.out.println(words);
	System.out.println("**********************");
		
      List<List<String>> nestedList=Arrays.asList(
		Arrays.asList("a","b") ,
		Arrays.asList("c","d") ,
		Arrays.asList("e")

      );
      List<String> flatList=nestedList.stream()
    		  						   .flatMap(List::stream)
    		  						   .collect(Collectors.toList());
      System.out.println(flatList);
	}

}
