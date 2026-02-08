package com.logicalstatements1.whileloops;

public class DoWhile {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("main method");
			int n=5;
			do {
				System.out.println("hello");
				Thread.sleep(1000);
				n++;
				
			}while(n<10);
				System.out.println("bye");
			
		}

	}


