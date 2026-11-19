package com.collectionsframework;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

//wap to find count for each character?or occurences of the character
//Java-->J=1,a=2,v=1
//aabbbbcccccdd-->a=2,b=4,c=5,d=2
public class TestMapDemo3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String str=sc.next();//java
		
		//Map<Character,Integer>map=new HashMap<>();
		Map<Character,Integer>map=new LinkedHashMap<>();
		char[] ch=str.toCharArray();
		for(char c:ch) {
			if(map.containsKey(c)) {
			map.put(c, map.get(c)+1);	
			}else {
				map.put(c, 1);
			}
		}
        System.out.println(map);
//		Set<Entry<Character,Integer>>entries=map.entrySet();
//		for(Entry<Character,Integer>entry:entries) {
//			System.out.println(entry.getKey()+"->"+entry.getValue());
//		}
	}

}
