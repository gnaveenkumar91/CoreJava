package com.collectionsframework;
//set
import java.util.HashSet;
import java.util.Set;

public class TestCollectionDemo16 {

	public static void main(String[] args) {
		Set<Integer> s1 = new HashSet<>();
		s1.add(10);//16)10( --->10-->remainder
		s1.add(1);//16)1(-->1
		s1.add(32);//16)32(-->0
		s1.add(51);//16)51(-->3
		s1.add(5);//16)5(-->5
		s1.add(3);//16)3(-->3
		s1.add(68);//16)68(-->4
		s1.add(null);
	    //System.out.println(s1.add(null));
		//System.out.println(	s1.add(68));//if we add duplicate elements we will not get any error but its retrun false
		System.out.println(s1);// 32 1 51 3 68 5 10
		
		System.out.println("_----------------------------------");
		Set<String> s = new HashSet<>();
		System.out.println(s.add("j2ee"));//if we add duplicate elements we will get any error but its retrun false
		System.out.println(s.add("j2ee"));
		System.out.println(s.add("j2ee"));
		s.add("j2me");
		s.add("j2se");
		s.add("Spring");
		s.add("Spring boot");
		System.out.println(s);

	}

}
