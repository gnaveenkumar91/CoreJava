package com.fileio;

import java.io.FileReader;
import java.io.IOException;

public class TestFileIODemo4 {

	public static void main(String[] args) throws IOException, InterruptedException {
      System.out.println("main method started");
      FileReader fr=new FileReader("D:\\jfsb65\\corejava\\naveen\\Test.txt");
      int i=fr.read();//reads a single value
      while(i!=-1) {
    	 Thread.sleep(100);
    	 System.out.print((char)i);
    	 i=fr.read();
      }
	}

}
