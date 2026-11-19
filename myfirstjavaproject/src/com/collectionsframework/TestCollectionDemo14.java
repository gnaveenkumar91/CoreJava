package com.collectionsframework;

import java.util.Stack;

//Stack : LIFO
public class TestCollectionDemo14 {

	public static void main(String[] args) {
		Stack<String> s=new Stack<>();
		//System.out.println(s.pop());EmptyStackException - if this stack is empty.
		s.push("J2SE");
		s.push("J2ee");
		s.push("Servlets");
		s.push("JDBC");
		s.push("JPA");
		s.push("Spring");
		s.push("SPRING Boot");
      
		System.out.println(s);
		System.out.println(s.search("Spring"));//return position if it is empty returns -1
		System.out.println(s.peek());
		System.out.println(s.pop());
		System.out.println(s.peek());
		

	}

}
