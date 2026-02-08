package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

public class TestExCh24 {

	public static void main(String[] args) {
		System.out.println("main method started");
		File f=new File("D:\\movies\\naveen.pdf");
		
		try {
			System.out.println("in try");
			f.createNewFile();//Unhandled exception type IOException
		    System.out.println("file created successfully ");
		} catch (IOException e) {
			
			System.err.println(e.toString());
			e.printStackTrace();
		}
		System.out.println("main method ended");

	}

}
