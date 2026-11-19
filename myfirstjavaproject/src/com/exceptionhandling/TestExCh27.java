package com.exceptionhandling;
//FilenotFound 
import java.io.FileReader;
import java.io.IOException;

public class TestExCh27 {

	public static void main(String[] args) throws IOException, InterruptedException  {
		FileReader fr=new FileReader("D:\\movies\\Bramarambhaa.txt");
		int n=fr.read();
		while(n!=-1) {
			Thread.sleep(200);
			System.out.print((char)n);
			n=fr.read();
		}
		
		

	}

}
