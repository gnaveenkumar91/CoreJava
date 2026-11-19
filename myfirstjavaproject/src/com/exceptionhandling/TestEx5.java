package com.exceptionhandling;

import java.io.File;
import java.io.IOException;
//CHE
public class TestEx5 {

	public static void main(String[] args) {
		
		  File f=new File(" "); 
		  System.out.println("main method started");
		  System.out.println(f.getAbsolutePath());
		  //Unhandled exception type IOException
		  try {
		  f.createNewFile();
		  }catch(IOException e) {
			  System.err.println("in catch");
			  e.printStackTrace();
		  }
		  System.out.println("Grasfull termination");
	}

}
