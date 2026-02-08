package com.stringhandling;

import java.util.Date;

public class TestPerson {

	public static void main(String[] args) {
		// create a mutable Date object
		Date d1 = new Date();
		System.out.println("original date(d1): " + d1);

		// create immutable person object
		Person p = new Person("Srikanth", d1);

		System.out.println("person name : " + p.getName());
		System.out.println("person DOB : " + p.getDob());

		// Try to modify original date d1
		d1.setTime(0);// changing the date externally
		System.out.println("\nAfter modifying d1:");
		System.out.println("Modified d1 : " + d1);
		System.out.println("person DOB : " + p.getDob());// should NOT change
        //try to modifying person DOB through getters
		Date dobFromPerson=p.getDob();
		dobFromPerson.setTime(99999999);
		
		System.out.println("\nAfter modyfing date from getter:");
		System.out.println("modfied dobFromPerson:"+dobFromPerson);
		System.out.println("person DOB :"+p.getDob());//still NOT change
	}

}
