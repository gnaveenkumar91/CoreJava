package com.collectionsframework;

import java.util.LinkedList;
import java.util.Queue;

//Queue-->>>>FIFO
public class TestQueueDemo {

	public static void main(String[] args) {
		Queue<Integer>q1=new LinkedList<>();
//		q1.add(10);
//		q1.add(40);
//		q1.add(30);
//		q1.add(20);
//		q1.add(50);
//		System.out.println(q1.remove());
//		System.out.println(q1.element());
		//System.out.println(q1);//when queue is empty-->java.util.NoSuchElementException
        
//		q1.offer(10);
//		q1.offer(40);
//		q1.offer(30);
//		q1.offer(20);
//		q1.offer(50);
		System.out.println(q1.poll());//null 
		System.out.println(q1.peek());//null 
		System.out.println(q1);//when queue is empty-->no exception.null,null,[]
		
	}

}
