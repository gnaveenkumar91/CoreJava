package com.fileio;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class TestFileIODemo6 {

	public static void main(String[] args) throws FileNotFoundException {
		
		PrintWriter pw=new PrintWriter("D:\\jfsb65\\corejava\\naveen\\Test2.txt");
		pw.println("welcome to new file");
		pw.println('A');
		pw.println(100);
		pw.println(10998790L);
		pw.println();
		pw.println(false);
		pw.println(3.4F);
		
		pw.flush();
		pw.close();
		System.out.println("main method ended");

	}

}
