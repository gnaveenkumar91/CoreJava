package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo10 {

	public static void main(String[] args) {
		List<String> l1=new ArrayList<>();
		System.out.println(l1.size());//0
		//List<String> l2=new ArrayList<>(20);
		List<String> l2=new ArrayList<>();//by defalut capacity is 10 when u add the first element
		l2.add("ram");                    //10-->11th element the size will be 15(half of the current elements)
		//System.out.println(l1.get(2));//java.lang.IndexOutOfBoundsException
		l2.add("mahi");
		l2.add("sudha");
		l2.add("naveen");
		l2.add("rani");
		l2.add("sambha");
		l2.add("savitha");
		l2.add("saroja");
		l2.add("priya");
		l2.add("sai");
		
		l2.add("Ala Kadhu ra Pichodaaa");//15
		l2.add("Ala Kadhu ra Pichodaaa");
		l2.add("Ala Kadhu ra Pichodaaa");
		l2.add("Ala Kadhu ra Pichodaaa");
		l2.add("Ala Kadhu ra Pichodaaa");
		l2.add("Ala Kadhu ra Pichodaaa");
	
		System.out.println(l2.size());
		//Only size() is available publicly.
		//Capacity is internal implementation detail.
	}

}
