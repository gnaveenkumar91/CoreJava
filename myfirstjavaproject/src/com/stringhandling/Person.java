package com.stringhandling;

import java.sql.Date;

public class Person {
      private final String name;
      private final Date dob;//mutable class
	  public Person(String name, java.util.Date d1) {
		this.name = name;
		this.dob = new Date(d1.getTime());//create copy
	  }
	  public String getName() {
		  return name;
	  }
	  public Date getDob() {
		  return new Date(dob.getTime());//return copy
	  }
	  

}
