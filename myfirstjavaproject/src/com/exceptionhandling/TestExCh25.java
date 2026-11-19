package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

public class TestExCh25 {

	public static void main(String[] args) throws IOException  {
		System.out.println("mainmethod started");
		File f=new File("D:\\movies\\Bramarambhaa.txt");
		f.createNewFile();
		System.out.println("successfully created");
		
		System.out.println("main method ended");

	}

}
