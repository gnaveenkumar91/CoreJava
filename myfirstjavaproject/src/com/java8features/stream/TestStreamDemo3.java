package com.java8features.stream;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestStreamDemo3 {

	public static void main(String[] args) {
    List<String> names=Arrays.asList("Java","J2SE","Spring","SpringBoot","Servlets","Microservices","JPA");
	List<String>updatedNames=names.stream()
								  .filter(s -> s.startsWith("J") || s.endsWith("s")).sorted()
								  .map(s->s+" - Vcube")
								  .map(String::toUpperCase)
								  .sorted()
								  .limit(3)
								  .collect(Collectors.toList());
	//updatedNames.forEach(System.out::println);
	Consumer<String> c=s -> System.out.println(s);
	updatedNames.forEach(c);
			
		
		
	}

}
